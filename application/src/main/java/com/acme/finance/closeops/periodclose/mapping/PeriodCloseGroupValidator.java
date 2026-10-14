package com.acme.finance.closeops.periodclose.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a period close group. */
public record PeriodCloseGroupValidator(List<PeriodCloseGroupRule> rules) {
    public List<String> validate(PeriodCloseGroup item) {
        List<String> problems = new ArrayList<>();
        for (PeriodCloseGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PeriodCloseGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PeriodCloseGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PeriodCloseGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
