package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardBundleTenorDaysRangeRule(int min, int max) implements AdaptivePurchaseCardBundleRule {
    @Override
    public List<String> check(AdaptivePurchaseCardBundle item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
