package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PurchaseCardMilestoneCodePrefixRule(String prefix) implements PurchaseCardMilestoneRule {
    @Override
    public List<String> check(PurchaseCardMilestone item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
