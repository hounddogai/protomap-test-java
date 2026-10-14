package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.HashMap;

public final class WeightedPurchaseCardAllocations {
    private WeightedPurchaseCardAllocations() {}

    /** Starts a weighted purchase card allocation in status requested. */
    public static WeightedPurchaseCardAllocation newWeightedPurchaseCardAllocation(String code, String label) {
        return new WeightedPurchaseCardAllocation(
                code,
                label,
                "",
                false,
                "",
                0.0,
                new HashMap<>(),
                WeightedPurchaseCardAllocationStatus.REQUESTED);
    }
}
