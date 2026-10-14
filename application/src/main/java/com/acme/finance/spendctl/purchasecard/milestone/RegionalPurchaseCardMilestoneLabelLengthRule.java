package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalPurchaseCardMilestoneLabelLengthRule(int maxLength) implements RegionalPurchaseCardMilestoneRule {
    @Override
    public List<String> check(RegionalPurchaseCardMilestone item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
