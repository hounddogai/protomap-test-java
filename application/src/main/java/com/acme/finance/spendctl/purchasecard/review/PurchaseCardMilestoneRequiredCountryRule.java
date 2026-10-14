package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardMilestoneRequiredCountryRule(String message) implements PurchaseCardMilestoneRule {
    @Override
    public List<String> check(PurchaseCardMilestone item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
