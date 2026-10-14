package com.acme.finance.closeops.periodclose.tier;

public final class GlobalPeriodCloseNotices {
    private GlobalPeriodCloseNotices() {}

    /** Starts a global period close notice in status created. */
    public static GlobalPeriodCloseNotice newGlobalPeriodCloseNotice(String code, String title) {
        return new GlobalPeriodCloseNotice(
                code,
                title,
                0,
                0.0,
                "",
                0,
                0.0,
                0,
                "",
                0.0,
                0.0,
                GlobalPeriodCloseNoticeStatus.CREATED);
    }
}
