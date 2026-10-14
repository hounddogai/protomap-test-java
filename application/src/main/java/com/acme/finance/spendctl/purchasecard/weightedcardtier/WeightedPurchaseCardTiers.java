package com.acme.finance.spendctl.purchasecard.weightedcardtier;

import java.util.ArrayList;

public final class WeightedPurchaseCardTiers {
    private WeightedPurchaseCardTiers() {}

    /** Starts a weighted purchase card tier in status idle. */
    public static WeightedPurchaseCardTier newWeightedPurchaseCardTier(String code, String name) {
        return new WeightedPurchaseCardTier(
                code,
                name,
                false,
                0,
                "",
                0,
                "",
                new ArrayList<>(),
                WeightedPurchaseCardTierStatus.IDLE);
    }
}
