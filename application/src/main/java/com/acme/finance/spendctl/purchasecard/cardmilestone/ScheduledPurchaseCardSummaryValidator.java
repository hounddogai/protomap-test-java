package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled purchase card summary. */
public record ScheduledPurchaseCardSummaryValidator(List<ScheduledPurchaseCardSummaryRule> rules) {
    public List<String> validate(ScheduledPurchaseCardSummary item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledPurchaseCardSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledPurchaseCardSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledPurchaseCardSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledPurchaseCardSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
