package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted receipt claim. */
public record WeightedReceiptClaimValidator(List<WeightedReceiptClaimRule> rules) {
    public List<String> validate(WeightedReceiptClaim item) {
        List<String> problems = new ArrayList<>();
        for (WeightedReceiptClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedReceiptClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedReceiptClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedReceiptClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
