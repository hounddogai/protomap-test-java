package com.acme.finance.spendctl.purchasecard.adjustment;

public final class PurchaseCardSummaries {
    private PurchaseCardSummaries() {}

    /** Starts a purchase card summary in status new. */
    public static PurchaseCardSummary newPurchaseCardSummary(String code, String name) {
        return new PurchaseCardSummary(code, name, "", "", 0, 0, "", 0, "", "", 0, PurchaseCardSummaryStatus.NEW);
    }
}
