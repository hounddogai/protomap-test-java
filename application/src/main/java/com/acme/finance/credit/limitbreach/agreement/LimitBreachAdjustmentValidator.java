package com.acme.finance.credit.limitbreach.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach adjustment. */
public record LimitBreachAdjustmentValidator(List<LimitBreachAdjustmentRule> rules) {
    public List<String> validate(LimitBreachAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachAdjustmentRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
