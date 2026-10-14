package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public record PendingPurchaseCardPolicyDurationMinutesRangeRule(
        int min,
        int max) implements PendingPurchaseCardPolicyRule {
    @Override
    public List<String> check(PendingPurchaseCardPolicy item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
