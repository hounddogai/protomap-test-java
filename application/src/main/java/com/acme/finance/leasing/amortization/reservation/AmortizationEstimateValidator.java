package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization estimate. */
public record AmortizationEstimateValidator(List<AmortizationEstimateRule> rules) {
    public List<String> validate(AmortizationEstimate item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
