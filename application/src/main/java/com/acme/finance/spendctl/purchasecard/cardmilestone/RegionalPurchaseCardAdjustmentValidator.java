package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional purchase card adjustment. */
public record RegionalPurchaseCardAdjustmentValidator(List<RegionalPurchaseCardAdjustmentRule> rules) {
    public List<String> validate(RegionalPurchaseCardAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (RegionalPurchaseCardAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalPurchaseCardAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalPurchaseCardAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalPurchaseCardAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
