package com.acme.finance.investor.capitalcall.manifest;

public final class CapitalCallNotices {
    private CapitalCallNotices() {}

    /** Starts a capital call notice in status draft. */
    public static CapitalCallNotice newCapitalCallNotice(String code, String label) {
        return new CapitalCallNotice(code, label, 0.0, false, 0, "", 0.0, 0.0, 0, 0, "", CapitalCallNoticeStatus.DRAFT);
    }
}
