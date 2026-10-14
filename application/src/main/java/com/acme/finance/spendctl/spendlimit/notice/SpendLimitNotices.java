package com.acme.finance.spendctl.spendlimit.notice;

public final class SpendLimitNotices {
    private SpendLimitNotices() {}

    /** Starts a spend limit notice in status draft. */
    public static SpendLimitNotice newSpendLimitNotice(String code, String name) {
        return new SpendLimitNotice(code, name, 0.0, false, "", 0.0, "", "", "", SpendLimitNoticeStatus.DRAFT);
    }
}
