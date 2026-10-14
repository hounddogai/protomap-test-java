package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling nexus mapping. */
public record RollingNexusMappingValidator(List<RollingNexusMappingRule> rules) {
    public List<String> validate(RollingNexusMapping item) {
        List<String> problems = new ArrayList<>();
        for (RollingNexusMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingNexusMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingNexusMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingNexusMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
