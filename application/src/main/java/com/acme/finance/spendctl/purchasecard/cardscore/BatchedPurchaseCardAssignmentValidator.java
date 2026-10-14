package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched purchase card assignment. */
public record BatchedPurchaseCardAssignmentValidator(List<BatchedPurchaseCardAssignmentRule> rules) {
    public List<String> validate(BatchedPurchaseCardAssignment item) {
        List<String> problems = new ArrayList<>();
        for (BatchedPurchaseCardAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedPurchaseCardAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedPurchaseCardAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedPurchaseCardAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
