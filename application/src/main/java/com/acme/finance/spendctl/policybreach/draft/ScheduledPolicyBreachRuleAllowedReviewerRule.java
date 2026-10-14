package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledPolicyBreachRuleAllowedReviewerRule(
        List<String> allowed) implements ScheduledPolicyBreachRuleRule {
    @Override
    public List<String> check(ScheduledPolicyBreachRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getReviewer()))) {
            return new ArrayList<>(List.of(String.format("reviewer %s is duplicated", item.getReviewer())));
        }
        return new ArrayList<>();
    }
}
