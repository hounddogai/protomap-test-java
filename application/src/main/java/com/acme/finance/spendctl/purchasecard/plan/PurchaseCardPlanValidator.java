package com.acme.finance.spendctl.purchasecard.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card plan. */
public record PurchaseCardPlanValidator(List<PurchaseCardPlanRule> rules) {
    public List<String> validate(PurchaseCardPlan item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
