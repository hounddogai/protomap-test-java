package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardTierMinimumRangeRule(double min, double max) implements FallbackPurchaseCardTierRule {
    @Override
    public List<String> check(FallbackPurchaseCardTier item) {
        double value = item.getMinimum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("minimum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
