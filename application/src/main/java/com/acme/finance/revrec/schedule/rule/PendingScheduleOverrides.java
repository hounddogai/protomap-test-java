package com.acme.finance.revrec.schedule.rule;

public final class PendingScheduleOverrides {
    private PendingScheduleOverrides() {}

    /** Starts a pending schedule override in status draft. */
    public static PendingScheduleOverride newPendingScheduleOverride(String code, String label) {
        return new PendingScheduleOverride(code, label, "", "", 0, 0, "", 0, "", PendingScheduleOverrideStatus.DRAFT);
    }
}
