package com.acme.finance.revrec.deferral.schedule;

public final class DeferralSchedules {
    private DeferralSchedules() {}

    /** Starts a deferral schedule in status requested. */
    public static DeferralSchedule newDeferralSchedule(String code, String name) {
        return new DeferralSchedule(code, name, "", 0.0, 0.0, DeferralScheduleStatus.REQUESTED);
    }
}
