package com.acme.finance.leasing.renewal.renewalschedule;

public final class ManualRenewalSchedules {
    private ManualRenewalSchedules() {}

    /** Starts a manual renewal schedule in status requested. */
    public static ManualRenewalSchedule newManualRenewalSchedule(String code, String label) {
        return new ManualRenewalSchedule(
                code,
                label,
                0,
                0.0,
                0,
                0.0,
                "",
                0.0,
                "",
                ManualRenewalScheduleStatus.REQUESTED);
    }
}
