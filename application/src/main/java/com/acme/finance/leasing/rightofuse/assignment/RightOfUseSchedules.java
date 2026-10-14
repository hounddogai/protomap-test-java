package com.acme.finance.leasing.rightofuse.assignment;

public final class RightOfUseSchedules {
    private RightOfUseSchedules() {}

    /** Starts a right of use schedule in status new. */
    public static RightOfUseSchedule newRightOfUseSchedule(String code, String name) {
        return new RightOfUseSchedule(code, name, 0.0, 0.0, 0, "", "", 0, "", 0.0, RightOfUseScheduleStatus.NEW);
    }
}
