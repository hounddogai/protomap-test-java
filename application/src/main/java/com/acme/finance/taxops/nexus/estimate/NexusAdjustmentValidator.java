package com.acme.finance.taxops.nexus.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus adjustment. */
public record NexusAdjustmentValidator(List<NexusAdjustmentRule> rules) {
    public List<String> validate(NexusAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (NexusAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
