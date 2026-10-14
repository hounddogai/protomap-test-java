package com.acme.finance.taxops.nexus.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched nexus profile. */
public record BatchedNexusProfileValidator(List<BatchedNexusProfileRule> rules) {
    public List<String> validate(BatchedNexusProfile item) {
        List<String> problems = new ArrayList<>();
        for (BatchedNexusProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedNexusProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedNexusProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedNexusProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
