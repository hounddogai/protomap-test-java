package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close mapping. */
public record PeriodCloseMappingValidator(List<PeriodCloseMappingRule> rules) {
    public List<String> validate(PeriodCloseMapping item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
