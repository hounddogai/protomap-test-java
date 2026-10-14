package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization milestone. */
public record AmortizationMilestoneValidator(List<AmortizationMilestoneRule> rules) {
    public List<String> validate(AmortizationMilestone item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
