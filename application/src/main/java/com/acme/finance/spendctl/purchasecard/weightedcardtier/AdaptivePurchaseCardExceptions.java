package com.acme.finance.spendctl.purchasecard.weightedcardtier;

public final class AdaptivePurchaseCardExceptions {
    private AdaptivePurchaseCardExceptions() {}

    /** Starts a adaptive purchase card exception in status idle. */
    public static AdaptivePurchaseCardException newAdaptivePurchaseCardException(String code, String name) {
        return new AdaptivePurchaseCardException(
                code,
                name,
                0.0,
                "",
                "",
                0.0,
                "",
                "",
                0.0,
                AdaptivePurchaseCardExceptionStatus.IDLE);
    }
}
