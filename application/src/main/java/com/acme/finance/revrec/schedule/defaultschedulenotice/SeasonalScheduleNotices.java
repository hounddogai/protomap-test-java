package com.acme.finance.revrec.schedule.defaultschedulenotice;

public final class SeasonalScheduleNotices {
    private SeasonalScheduleNotices() {}

    /** Starts a seasonal schedule notice in status open. */
    public static SeasonalScheduleNotice newSeasonalScheduleNotice(String code, String label) {
        return new SeasonalScheduleNotice(
                code,
                label,
                0.0,
                "",
                0,
                false,
                "",
                0,
                0.0,
                "",
                SeasonalScheduleNoticeStatus.OPEN);
    }
}
