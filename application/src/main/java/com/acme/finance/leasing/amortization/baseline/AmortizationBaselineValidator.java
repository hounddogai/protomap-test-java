package com.acme.finance.leasing.amortization.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization baseline. */
public record AmortizationBaselineValidator(List<AmortizationBaselineRule> rules) {
    public List<String> validate(AmortizationBaseline item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
