package com.acme.finance.spendctl.receipt.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted receipt rule. */
public record WeightedReceiptRuleValidator(List<WeightedReceiptRuleRule> rules) {
    public List<String> validate(WeightedReceiptRule item) {
        List<String> problems = new ArrayList<>();
        for (WeightedReceiptRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedReceiptRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedReceiptRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedReceiptRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
