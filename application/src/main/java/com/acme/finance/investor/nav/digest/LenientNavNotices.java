package com.acme.finance.investor.nav.digest;

public final class LenientNavNotices {
    private LenientNavNotices() {}

    /** Starts a lenient nav notice in status open. */
    public static LenientNavNotice newLenientNavNotice(String code, String label) {
        return new LenientNavNotice(code, label, 0.0, 0, "", 0.0, 0, "", LenientNavNoticeStatus.OPEN);
    }
}
