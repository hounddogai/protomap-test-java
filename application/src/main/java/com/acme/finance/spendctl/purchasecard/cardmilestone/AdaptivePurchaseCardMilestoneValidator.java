package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive purchase card milestone. */
public record AdaptivePurchaseCardMilestoneValidator(List<AdaptivePurchaseCardMilestoneRule> rules) {
    public List<String> validate(AdaptivePurchaseCardMilestone item) {
        List<String> problems = new ArrayList<>();
        for (AdaptivePurchaseCardMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptivePurchaseCardMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptivePurchaseCardMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptivePurchaseCardMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
