package com.acme.finance.closeops.periodclose.rule;

public final class PeriodCloseNotices {
    private PeriodCloseNotices() {}

    /** Starts a period close notice in status draft. */
    public static PeriodCloseNotice newPeriodCloseNotice(String code, String name) {
        return new PeriodCloseNotice(code, name, 0, "", 0, "", PeriodCloseNoticeStatus.DRAFT);
    }
}
