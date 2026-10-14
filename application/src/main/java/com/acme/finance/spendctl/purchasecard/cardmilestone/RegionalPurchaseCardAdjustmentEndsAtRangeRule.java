package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record RegionalPurchaseCardAdjustmentEndsAtRangeRule(
        int min,
        int max) implements RegionalPurchaseCardAdjustmentRule {
    @Override
    public List<String> check(RegionalPurchaseCardAdjustment item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
