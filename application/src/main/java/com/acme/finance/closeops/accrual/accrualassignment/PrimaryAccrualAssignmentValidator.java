package com.acme.finance.closeops.accrual.accrualassignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary accrual assignment. */
public record PrimaryAccrualAssignmentValidator(List<PrimaryAccrualAssignmentRule> rules) {
    public List<String> validate(PrimaryAccrualAssignment item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryAccrualAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryAccrualAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryAccrualAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryAccrualAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
