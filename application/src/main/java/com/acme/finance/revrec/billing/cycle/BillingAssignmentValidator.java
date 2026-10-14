package com.acme.finance.revrec.billing.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a billing assignment. */
public record BillingAssignmentValidator(List<BillingAssignmentRule> rules) {
    public List<String> validate(BillingAssignment item) {
        List<String> problems = new ArrayList<>();
        for (BillingAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BillingAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BillingAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BillingAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
