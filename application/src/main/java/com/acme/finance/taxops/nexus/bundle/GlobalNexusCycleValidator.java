package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global nexus cycle. */
public record GlobalNexusCycleValidator(List<GlobalNexusCycleRule> rules) {
    public List<String> validate(GlobalNexusCycle item) {
        List<String> problems = new ArrayList<>();
        for (GlobalNexusCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalNexusCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalNexusCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalNexusCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
