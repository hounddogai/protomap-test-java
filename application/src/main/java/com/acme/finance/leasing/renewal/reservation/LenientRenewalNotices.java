package com.acme.finance.leasing.renewal.reservation;

public final class LenientRenewalNotices {
    private LenientRenewalNotices() {}

    /** Starts a lenient renewal notice in status created. */
    public static LenientRenewalNotice newLenientRenewalNotice(String code, String title) {
        return new LenientRenewalNotice(code, title, "", 0.0, "", 0.0, LenientRenewalNoticeStatus.CREATED);
    }
}
