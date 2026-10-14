package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card profile. */
public record PurchaseCardProfileValidator(List<PurchaseCardProfileRule> rules) {
    public List<String> validate(PurchaseCardProfile item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
