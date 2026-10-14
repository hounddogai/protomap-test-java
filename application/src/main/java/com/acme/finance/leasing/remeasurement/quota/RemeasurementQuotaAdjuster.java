package com.acme.finance.leasing.remeasurement.quota;

/** One step of the remeasurement quota calculation. */
public interface RemeasurementQuotaAdjuster {
    String describe();

    double adjust(RemeasurementQuota item, double value);
}
