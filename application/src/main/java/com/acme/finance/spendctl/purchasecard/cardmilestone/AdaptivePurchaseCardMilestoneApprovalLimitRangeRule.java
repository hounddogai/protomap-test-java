package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardMilestoneApprovalLimitRangeRule(
        double min,
        double max) implements AdaptivePurchaseCardMilestoneRule {
    @Override
    public List<String> check(AdaptivePurchaseCardMilestone item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
