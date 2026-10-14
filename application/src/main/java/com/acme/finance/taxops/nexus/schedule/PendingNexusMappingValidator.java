package com.acme.finance.taxops.nexus.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending nexus mapping. */
public record PendingNexusMappingValidator(List<PendingNexusMappingRule> rules) {
    public List<String> validate(PendingNexusMapping item) {
        List<String> problems = new ArrayList<>();
        for (PendingNexusMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingNexusMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingNexusMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingNexusMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
