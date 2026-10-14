package com.acme.finance.leasing.renewal.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a renewal adjustment. */
public record RenewalAdjustmentValidator(List<RenewalAdjustmentRule> rules) {
    public List<String> validate(RenewalAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (RenewalAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RenewalAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RenewalAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RenewalAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
