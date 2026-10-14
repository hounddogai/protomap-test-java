package com.acme.finance.taxops.filing.segment;

public final class ScheduledFilingNotices {
    private ScheduledFilingNotices() {}

    /** Starts a scheduled filing notice in status proposed. */
    public static ScheduledFilingNotice newScheduledFilingNotice(String code, String label) {
        return new ScheduledFilingNotice(code, label, 0, "", "", 0.0, 0, 0.0, ScheduledFilingNoticeStatus.PROPOSED);
    }
}
