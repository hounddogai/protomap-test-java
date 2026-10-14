package com.acme.finance.spendctl.purchasecard.budget;

public final class PurchaseCardRequests {
    private PurchaseCardRequests() {}

    /** Starts a purchase card request in status planned. */
    public static PurchaseCardRequest newPurchaseCardRequest(String code, String title) {
        return new PurchaseCardRequest(code, title, 0, "", "", "", PurchaseCardRequestStatus.PLANNED);
    }
}
