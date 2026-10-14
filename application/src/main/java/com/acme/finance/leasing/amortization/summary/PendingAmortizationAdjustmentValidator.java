package com.acme.finance.leasing.amortization.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending amortization adjustment. */
public record PendingAmortizationAdjustmentValidator(List<PendingAmortizationAdjustmentRule> rules) {
    public List<String> validate(PendingAmortizationAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (PendingAmortizationAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingAmortizationAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingAmortizationAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingAmortizationAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
