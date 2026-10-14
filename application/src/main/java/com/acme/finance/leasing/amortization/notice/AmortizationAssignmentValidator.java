package com.acme.finance.leasing.amortization.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization assignment. */
public record AmortizationAssignmentValidator(List<AmortizationAssignmentRule> rules) {
    public List<String> validate(AmortizationAssignment item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
