package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive amortization adjustment. */
public record AdaptiveAmortizationAdjustmentValidator(List<AdaptiveAmortizationAdjustmentRule> rules) {
    public List<String> validate(AdaptiveAmortizationAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveAmortizationAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveAmortizationAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveAmortizationAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveAmortizationAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
