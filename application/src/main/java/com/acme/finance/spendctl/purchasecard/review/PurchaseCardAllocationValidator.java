package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card allocation. */
public record PurchaseCardAllocationValidator(List<PurchaseCardAllocationRule> rules) {
    public List<String> validate(PurchaseCardAllocation item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
