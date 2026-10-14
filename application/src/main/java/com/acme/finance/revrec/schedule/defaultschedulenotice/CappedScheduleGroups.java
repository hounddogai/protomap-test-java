package com.acme.finance.revrec.schedule.defaultschedulenotice;

public final class CappedScheduleGroups {
    private CappedScheduleGroups() {}

    /** Starts a capped schedule group in status proposed. */
    public static CappedScheduleGroup newCappedScheduleGroup(String code, String title) {
        return new CappedScheduleGroup(code, title, 0.0, false, false, CappedScheduleGroupStatus.PROPOSED);
    }
}
