package com.acme.finance.leasing.amortization.amortizationrule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional amortization rule. */
public record RegionalAmortizationRuleValidator(List<RegionalAmortizationRuleRule> rules) {
    public List<String> validate(RegionalAmortizationRule item) {
        List<String> problems = new ArrayList<>();
        for (RegionalAmortizationRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalAmortizationRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalAmortizationRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalAmortizationRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
