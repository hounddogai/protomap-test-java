package com.acme.finance.revrec.deferral.notice;

public final class DeferralNotices {
    private DeferralNotices() {}

    /** Starts a deferral notice in status new. */
    public static DeferralNotice newDeferralNotice(String code, String label) {
        return new DeferralNotice(code, label, "", "", false, 0.0, 0.0, 0.0, DeferralNoticeStatus.NEW);
    }
}
