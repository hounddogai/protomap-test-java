package com.acme.finance.investor.capitalcall.metric;

public final class DefaultCapitalCallNotices {
    private DefaultCapitalCallNotices() {}

    /** Starts a default capital call notice in status draft. */
    public static DefaultCapitalCallNotice newDefaultCapitalCallNotice(String code, String name) {
        return new DefaultCapitalCallNotice(code, name, false, 0, 0.0, 0.0, 0.0, DefaultCapitalCallNoticeStatus.DRAFT);
    }
}
