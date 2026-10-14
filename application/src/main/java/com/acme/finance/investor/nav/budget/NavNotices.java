package com.acme.finance.investor.nav.budget;

public final class NavNotices {
    private NavNotices() {}

    /** Starts a nav notice in status draft. */
    public static NavNotice newNavNotice(String code, String label) {
        return new NavNotice(code, label, 0.0, "", 0, 0, "", 0.0, "", 0.0, NavNoticeStatus.DRAFT);
    }
}
