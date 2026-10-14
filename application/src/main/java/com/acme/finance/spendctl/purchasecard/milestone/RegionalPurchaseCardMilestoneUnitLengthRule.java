package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalPurchaseCardMilestoneUnitLengthRule(int maxLength) implements RegionalPurchaseCardMilestoneRule {
    @Override
    public List<String> check(RegionalPurchaseCardMilestone item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
