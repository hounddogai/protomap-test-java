package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedPurchaseCardBundleRules {
    private WeightedPurchaseCardBundleRules() {}

    public static WeightedPurchaseCardBundleValidator defaultWeightedPurchaseCardBundleValidator() {
        return new WeightedPurchaseCardBundleValidator(
                new ArrayList<>(List.of(
                        new WeightedPurchaseCardBundleApprovedGuardRule(1.7),
                        new WeightedPurchaseCardBundleMarginRangeRule(0.4, 4907.1),
                        new WeightedPurchaseCardBundleRateRangeRule(3.7, 2963.6))));
    }
}
