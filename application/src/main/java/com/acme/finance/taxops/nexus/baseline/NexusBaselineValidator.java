package com.acme.finance.taxops.nexus.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus baseline. */
public record NexusBaselineValidator(List<NexusBaselineRule> rules) {
    public List<String> validate(NexusBaseline item) {
        List<String> problems = new ArrayList<>();
        for (NexusBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
