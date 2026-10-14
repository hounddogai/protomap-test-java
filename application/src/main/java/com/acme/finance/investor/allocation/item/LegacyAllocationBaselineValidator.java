package com.acme.finance.investor.allocation.item;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy allocation baseline. */
public record LegacyAllocationBaselineValidator(List<LegacyAllocationBaselineRule> rules) {
    public List<String> validate(LegacyAllocationBaseline item) {
        List<String> problems = new ArrayList<>();
        for (LegacyAllocationBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyAllocationBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyAllocationBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyAllocationBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
