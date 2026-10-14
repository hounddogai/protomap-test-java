package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a accrual adjustment. */
public record AccrualAdjustmentValidator(List<AccrualAdjustmentRule> rules) {
    public List<String> validate(AccrualAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (AccrualAdjustmentRule rule : rules) {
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

    public void requireValid(AccrualAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AccrualAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AccrualAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
