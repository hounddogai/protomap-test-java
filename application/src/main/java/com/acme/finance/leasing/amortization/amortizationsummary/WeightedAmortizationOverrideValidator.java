package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted amortization override. */
public record WeightedAmortizationOverrideValidator(List<WeightedAmortizationOverrideRule> rules) {
    public List<String> validate(WeightedAmortizationOverride item) {
        List<String> problems = new ArrayList<>();
        for (WeightedAmortizationOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedAmortizationOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedAmortizationOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedAmortizationOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
