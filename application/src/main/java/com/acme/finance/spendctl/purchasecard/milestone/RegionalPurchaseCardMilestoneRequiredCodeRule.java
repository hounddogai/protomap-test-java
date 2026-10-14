package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalPurchaseCardMilestoneRequiredCodeRule(
        String message) implements RegionalPurchaseCardMilestoneRule {
    @Override
    public List<String> check(RegionalPurchaseCardMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
