package com.acme.finance.taxops.provision.schedule;

public final class ProvisionSchedules {
    private ProvisionSchedules() {}

    /** Starts a provision schedule in status proposed. */
    public static ProvisionSchedule newProvisionSchedule(String code, String name) {
        return new ProvisionSchedule(code, name, 0.0, "", false, ProvisionScheduleStatus.PROPOSED);
    }
}
