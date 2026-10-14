package com.acme.finance.spendctl.purchasecard.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default purchase card preference. */
public record DefaultPurchaseCardPreferenceValidator(List<DefaultPurchaseCardPreferenceRule> rules) {
    public List<String> validate(DefaultPurchaseCardPreference item) {
        List<String> problems = new ArrayList<>();
        for (DefaultPurchaseCardPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultPurchaseCardPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultPurchaseCardPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultPurchaseCardPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
