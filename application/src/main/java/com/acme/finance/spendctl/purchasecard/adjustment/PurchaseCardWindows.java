package com.acme.finance.spendctl.purchasecard.adjustment;

public final class PurchaseCardWindows {
    private PurchaseCardWindows() {}

    /** Starts a purchase card window in status planned. */
    public static PurchaseCardWindow newPurchaseCardWindow(String code, String title) {
        return new PurchaseCardWindow(code, title, 0, 0, false, 0, 0.0, PurchaseCardWindowStatus.PLANNED);
    }
}
