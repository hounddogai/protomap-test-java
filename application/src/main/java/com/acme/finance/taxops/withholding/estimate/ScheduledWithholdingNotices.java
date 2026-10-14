package com.acme.finance.taxops.withholding.estimate;

public final class ScheduledWithholdingNotices {
    private ScheduledWithholdingNotices() {}

    /** Starts a scheduled withholding notice in status created. */
    public static ScheduledWithholdingNotice newScheduledWithholdingNotice(String code, String name) {
        return new ScheduledWithholdingNotice(
                code,
                name,
                false,
                0.0,
                0,
                "",
                "",
                0.0,
                0,
                0.0,
                ScheduledWithholdingNoticeStatus.CREATED);
    }
}
