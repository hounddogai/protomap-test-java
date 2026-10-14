package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPurchaseCardTierRules {
    private FallbackPurchaseCardTierRules() {}

    public static FallbackPurchaseCardTierValidator defaultFallbackPurchaseCardTierValidator() {
        return new FallbackPurchaseCardTierValidator(
                new ArrayList<>(List.of(
                        new FallbackPurchaseCardTierCodeLengthRule(64),
                        new FallbackPurchaseCardTierRequiredLabelRule("fallback purchase card tier needs this field"),
                        new FallbackPurchaseCardTierMinimumRangeRule(6.6, 1251.0),
                        new FallbackPurchaseCardTierRequiredContactEmailRule("fallback purchase card tier needs this field"),
                        new FallbackPurchaseCardTierUpdatedAtRangeRule(120, 1000))));
    }
}
