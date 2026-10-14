package com.acme.finance.revrec.schedule.notice;

public final class ScheduleNotices {
    private ScheduleNotices() {}

    /** Starts a schedule notice in status open. */
    public static ScheduleNotice newScheduleNotice(String code, String name) {
        return new ScheduleNotice(code, name, 0.0, 0.0, "", 0, "", 0, "", "", 0, ScheduleNoticeStatus.OPEN);
    }
}
