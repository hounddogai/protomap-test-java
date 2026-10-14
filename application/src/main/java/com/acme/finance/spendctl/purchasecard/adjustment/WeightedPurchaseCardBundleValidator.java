package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted purchase card bundle. */
public record WeightedPurchaseCardBundleValidator(List<WeightedPurchaseCardBundleRule> rules) {
    public List<String> validate(WeightedPurchaseCardBundle item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPurchaseCardBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedPurchaseCardBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPurchaseCardBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPurchaseCardBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
