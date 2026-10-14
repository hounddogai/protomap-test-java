package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered credit line assignment. */
public record TieredCreditLineAssignmentValidator(List<TieredCreditLineAssignmentRule> rules) {
    public List<String> validate(TieredCreditLineAssignment item) {
        List<String> problems = new ArrayList<>();
        for (TieredCreditLineAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredCreditLineAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredCreditLineAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredCreditLineAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
