package com.acme.finance.leasing.renewal.forecast;

public final class RenewalNotices {
    private RenewalNotices() {}

    /** Starts a renewal notice in status open. */
    public static RenewalNotice newRenewalNotice(String code, String title) {
        return new RenewalNotice(code, title, "", 0, "", 0.0, false, RenewalNoticeStatus.OPEN);
    }
}
