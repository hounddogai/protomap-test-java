package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled purchase card bundle. */
public record ScheduledPurchaseCardBundleValidator(List<ScheduledPurchaseCardBundleRule> rules) {
    public List<String> validate(ScheduledPurchaseCardBundle item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledPurchaseCardBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledPurchaseCardBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledPurchaseCardBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledPurchaseCardBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
