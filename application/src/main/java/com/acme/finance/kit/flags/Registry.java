package com.acme.finance.kit.flags;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/** Registry holds the flags of a process by name. */
public record Registry(Map<String, Flag> flags) {
    public void register(Flag flag) {
        flags.put(flag.name(), flag);
    }

    public boolean enabled(String name, String subject) {
        Flag found = flags.get(name);
        if (found == null) {
            return false;
        }
        if (!found.enabled()) {
            return false;
        }
        return found.strategy().allows(subject);
    }

    public List<String> names() {
        return new ArrayList<>(new TreeSet<>(flags.keySet()));
    }
}
