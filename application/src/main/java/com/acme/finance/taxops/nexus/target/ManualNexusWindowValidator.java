package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual nexus window. */
public record ManualNexusWindowValidator(List<ManualNexusWindowRule> rules) {
    public List<String> validate(ManualNexusWindow item) {
        List<String> problems = new ArrayList<>();
        for (ManualNexusWindowRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualNexusWindow item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualNexusWindow> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualNexusWindow item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
