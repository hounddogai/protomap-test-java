package com.acme.finance.spendctl.policybreach.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped policy breach adjustment. */
public record CappedPolicyBreachAdjustmentValidator(List<CappedPolicyBreachAdjustmentRule> rules) {
    public List<String> validate(CappedPolicyBreachAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (CappedPolicyBreachAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedPolicyBreachAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedPolicyBreachAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedPolicyBreachAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
