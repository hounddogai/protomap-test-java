package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy amortization budget. */
public record LegacyAmortizationBudgetValidator(List<LegacyAmortizationBudgetRule> rules) {
    public List<String> validate(LegacyAmortizationBudget item) {
        List<String> problems = new ArrayList<>();
        for (LegacyAmortizationBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyAmortizationBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyAmortizationBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyAmortizationBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
