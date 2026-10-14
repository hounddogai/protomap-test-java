package com.acme.finance.leasing.amortization.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary amortization cycle. */
public record PrimaryAmortizationCycleValidator(List<PrimaryAmortizationCycleRule> rules) {
    public List<String> validate(PrimaryAmortizationCycle item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryAmortizationCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryAmortizationCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryAmortizationCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryAmortizationCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
