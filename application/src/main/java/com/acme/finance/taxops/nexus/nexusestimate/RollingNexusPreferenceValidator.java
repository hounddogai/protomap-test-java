package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling nexus preference. */
public record RollingNexusPreferenceValidator(List<RollingNexusPreferenceRule> rules) {
    public List<String> validate(RollingNexusPreference item) {
        List<String> problems = new ArrayList<>();
        for (RollingNexusPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingNexusPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingNexusPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingNexusPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
