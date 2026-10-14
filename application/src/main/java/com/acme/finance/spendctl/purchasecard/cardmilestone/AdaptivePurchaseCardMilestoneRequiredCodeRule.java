package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardMilestoneRequiredCodeRule(
        String message) implements AdaptivePurchaseCardMilestoneRule {
    @Override
    public List<String> check(AdaptivePurchaseCardMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
