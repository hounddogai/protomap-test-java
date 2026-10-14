package com.acme.finance.spendctl.purchasecard.policy;

public final class TieredPurchaseCardExceptions {
    private TieredPurchaseCardExceptions() {}

    /** Starts a tiered purchase card exception in status new. */
    public static TieredPurchaseCardException newTieredPurchaseCardException(String code, String label) {
        return new TieredPurchaseCardException(
                code,
                label,
                0.0,
                0.0,
                0.0,
                0,
                0.0,
                0.0,
                "",
                "",
                0,
                TieredPurchaseCardExceptionStatus.NEW);
    }
}
