package com.acme.finance.spendctl.purchasecard.plan;

public final class PurchaseCardNotices {
    private PurchaseCardNotices() {}

    /** Starts a purchase card notice in status requested. */
    public static PurchaseCardNotice newPurchaseCardNotice(String code, String title) {
        return new PurchaseCardNotice(code, title, 0.0, 0, 0, 0, 0, PurchaseCardNoticeStatus.REQUESTED);
    }
}
