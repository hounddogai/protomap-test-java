package com.acme.finance.spendctl.receipt.notice;

public final class AdaptiveReceiptNotices {
    private AdaptiveReceiptNotices() {}

    /** Starts a adaptive receipt notice in status requested. */
    public static AdaptiveReceiptNotice newAdaptiveReceiptNotice(String code, String name) {
        return new AdaptiveReceiptNotice(code, name, "", 0, 0.0, 0.0, AdaptiveReceiptNoticeStatus.REQUESTED);
    }
}
