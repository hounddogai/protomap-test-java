package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record WeightedPurchaseCardBundleMarginRangeRule(
        double min,
        double max) implements WeightedPurchaseCardBundleRule {
    @Override
    public List<String> check(WeightedPurchaseCardBundle item) {
        double value = item.getMargin();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("margin %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
