package com.acme.finance.revrec.schedule.allocation;

public final class ScheduleQuotas {
    private ScheduleQuotas() {}

    /** Starts a schedule quota in status idle. */
    public static ScheduleQuota newScheduleQuota(String code, String title) {
        return new ScheduleQuota(code, title, 0, "", 0, ScheduleQuotaStatus.IDLE);
    }
}
