package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a nexus allocation. */
public record NexusAllocationValidator(List<NexusAllocationRule> rules) {
    public List<String> validate(NexusAllocation item) {
        List<String> problems = new ArrayList<>();
        for (NexusAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(NexusAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<NexusAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (NexusAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
