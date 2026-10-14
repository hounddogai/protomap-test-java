package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardPolicyCostRangeRule(
        double min,
        double max) implements FallbackPurchaseCardPolicyRule {
    @Override
    public List<String> check(FallbackPurchaseCardPolicy item) {
        double value = item.getCost();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("cost %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
