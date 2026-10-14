package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card tier. */
public record PurchaseCardTierValidator(List<PurchaseCardTierRule> rules) {
    public List<String> validate(PurchaseCardTier item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
