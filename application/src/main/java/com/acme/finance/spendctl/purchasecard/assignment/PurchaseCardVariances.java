package com.acme.finance.spendctl.purchasecard.assignment;

import java.util.HashMap;

public final class PurchaseCardVariances {
    private PurchaseCardVariances() {}

    /** Starts a purchase card variance in status created. */
    public static PurchaseCardVariance newPurchaseCardVariance(String code, String label) {
        return new PurchaseCardVariance(
                code,
                label,
                "",
                new HashMap<>(),
                "",
                0,
                0,
                0,
                PurchaseCardVarianceStatus.CREATED);
    }
}
