package com.acme.finance.revrec.schedule.allocation;

/** One step of the schedule quota calculation. */
public interface ScheduleQuotaFactor {
    String describe();

    double adjust(ScheduleQuota item, double value);
}
