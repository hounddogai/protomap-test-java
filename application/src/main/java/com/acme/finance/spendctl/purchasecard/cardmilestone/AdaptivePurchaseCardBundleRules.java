package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePurchaseCardBundleRules {
    private AdaptivePurchaseCardBundleRules() {}

    public static AdaptivePurchaseCardBundleValidator defaultAdaptivePurchaseCardBundleValidator() {
        return new AdaptivePurchaseCardBundleValidator(
                new ArrayList<>(List.of(
                        new AdaptivePurchaseCardBundleTagsLimitRule(32, new ArrayList<>()),
                        new AdaptivePurchaseCardBundleVisibleGuardRule(1.3),
                        new AdaptivePurchaseCardBundleTenorDaysRangeRule(1000, 1000),
                        new AdaptivePurchaseCardBundleCodePrefixRule("REF"),
                        new AdaptivePurchaseCardBundleRequiredCodeRule("adaptive purchase card bundle needs this field"),
                        new AdaptivePurchaseCardBundleScoreRangeRule(1.4, 2055.7))));
    }
}
