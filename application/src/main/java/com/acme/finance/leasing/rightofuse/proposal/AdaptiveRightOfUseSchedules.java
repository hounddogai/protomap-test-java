package com.acme.finance.leasing.rightofuse.proposal;

public final class AdaptiveRightOfUseSchedules {
    private AdaptiveRightOfUseSchedules() {}

    /** Starts a adaptive right of use schedule in status draft. */
    public static AdaptiveRightOfUseSchedule newAdaptiveRightOfUseSchedule(String code, String name) {
        return new AdaptiveRightOfUseSchedule(
                code,
                name,
                0.0,
                0,
                "",
                false,
                "",
                "",
                0.0,
                "",
                "",
                AdaptiveRightOfUseScheduleStatus.DRAFT);
    }
}
