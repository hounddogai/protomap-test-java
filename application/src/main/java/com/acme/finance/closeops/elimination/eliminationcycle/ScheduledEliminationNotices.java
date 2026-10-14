package com.acme.finance.closeops.elimination.eliminationcycle;

public final class ScheduledEliminationNotices {
    private ScheduledEliminationNotices() {}

    /** Starts a scheduled elimination notice in status open. */
    public static ScheduledEliminationNotice newScheduledEliminationNotice(String code, String label) {
        return new ScheduledEliminationNotice(
                code,
                label,
                "",
                "",
                0.0,
                0,
                "",
                "",
                0.0,
                false,
                false,
                ScheduledEliminationNoticeStatus.OPEN);
    }
}
