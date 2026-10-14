package com.acme.finance.spendctl.receipt.draft;

public final class ReceiptNotices {
    private ReceiptNotices() {}

    /** Starts a receipt notice in status idle. */
    public static ReceiptNotice newReceiptNotice(String code, String name) {
        return new ReceiptNotice(code, name, "", 0.0, "", "", "", 0, 0, 0, 0.0, ReceiptNoticeStatus.IDLE);
    }
}
