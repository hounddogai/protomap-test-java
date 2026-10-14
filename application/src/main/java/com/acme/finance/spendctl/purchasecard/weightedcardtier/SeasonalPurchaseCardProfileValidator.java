package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal purchase card profile. */
public record SeasonalPurchaseCardProfileValidator(List<SeasonalPurchaseCardProfileRule> rules) {
    public List<String> validate(SeasonalPurchaseCardProfile item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalPurchaseCardProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalPurchaseCardProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalPurchaseCardProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalPurchaseCardProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
