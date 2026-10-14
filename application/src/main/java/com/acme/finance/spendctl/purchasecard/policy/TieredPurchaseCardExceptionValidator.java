package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered purchase card exception. */
public record TieredPurchaseCardExceptionValidator(List<TieredPurchaseCardExceptionRule> rules) {
    public List<String> validate(TieredPurchaseCardException item) {
        List<String> problems = new ArrayList<>();
        for (TieredPurchaseCardExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredPurchaseCardException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredPurchaseCardException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredPurchaseCardException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
