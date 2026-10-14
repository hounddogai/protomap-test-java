package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card milestone. */
public record PurchaseCardMilestoneValidator(List<PurchaseCardMilestoneRule> rules) {
    public List<String> validate(PurchaseCardMilestone item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardMilestoneRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
