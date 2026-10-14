package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardMilestoneNameLengthRule(int maxLength) implements AdaptivePurchaseCardMilestoneRule {
    @Override
    public List<String> check(AdaptivePurchaseCardMilestone item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
