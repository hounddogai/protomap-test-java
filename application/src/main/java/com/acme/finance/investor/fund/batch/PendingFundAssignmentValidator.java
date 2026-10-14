package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending fund assignment. */
public record PendingFundAssignmentValidator(List<PendingFundAssignmentRule> rules) {
    public List<String> validate(PendingFundAssignment item) {
        List<String> problems = new ArrayList<>();
        for (PendingFundAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingFundAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingFundAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingFundAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
