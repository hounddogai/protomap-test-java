package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive purchase card bundle. */
public record AdaptivePurchaseCardBundleValidator(List<AdaptivePurchaseCardBundleRule> rules) {
    public List<String> validate(AdaptivePurchaseCardBundle item) {
        List<String> problems = new ArrayList<>();
        for (AdaptivePurchaseCardBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptivePurchaseCardBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptivePurchaseCardBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptivePurchaseCardBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
