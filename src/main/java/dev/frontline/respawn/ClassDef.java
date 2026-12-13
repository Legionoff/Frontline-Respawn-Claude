package dev.frontline.respawn;

import com.google.gson.JsonElement;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** A selectable class: a full inventory snapshot (slots 0-35 inventory, 36-39 boots..helmet, 40 off hand). */
public final class ClassDef {
	public String name;
	/** item shown in the menu; null = first item of the hotbar */
	public JsonElement icon;
	/** inventory slot -> serialized item stack */
	public Map<Integer, JsonElement> items = new TreeMap<>();
	/** the team this class belongs to (RED, BLUE, ...): every team has its own list of classes */
	public String team;
	/** old model (one class for several teams); only read once to convert old files, see RData.migrate */
	public List<String> teams = new ArrayList<>();

	public ClassDef() {}

	public ClassDef(String name) {
		this.name = name;
	}

	/** A copy of this class for another team (or the same one) under a new name. */
	public ClassDef copyTo(String teamName, String newName) {
		ClassDef c = copy(newName);
		c.team = teamName;
		c.teams = new ArrayList<>();
		return c;
	}

	public ClassDef copy(String newName) {
		ClassDef c = new ClassDef(newName);
		c.team = team;
		c.icon = icon == null ? null : icon.deepCopy();
		for (Map.Entry<Integer, JsonElement> e : items.entrySet()) c.items.put(e.getKey(), e.getValue().deepCopy());
		c.teams = new ArrayList<>(teams);
		return c;
	}

	public boolean allows(dev.frontline.Team t) {
		return t != null && t.name().equals(team);
	}
}
