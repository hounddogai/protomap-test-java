package com.acme.finance.revrec.schedule.schedulebatch;

/** One step of the capped schedule quota calculation. */
public interface CappedScheduleQuotaAdjuster {
    String describe();

    double adjust(CappedScheduleQuota item, double value);
}
