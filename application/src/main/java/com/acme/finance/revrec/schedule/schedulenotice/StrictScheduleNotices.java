package com.acme.finance.revrec.schedule.schedulenotice;

public final class StrictScheduleNotices {
    private StrictScheduleNotices() {}

    /** Starts a strict schedule notice in status proposed. */
    public static StrictScheduleNotice newStrictScheduleNotice(String code, String title) {
        return new StrictScheduleNotice(
                code,
                title,
                "",
                "",
                "",
                false,
                false,
                false,
                0,
                StrictScheduleNoticeStatus.PROPOSED);
    }
}
