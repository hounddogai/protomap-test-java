package com.acme.finance.leasing.renewal.summary;

/** One step of the batched renewal schedule calculation. */
public interface BatchedRenewalScheduleModifier {
    String describe();

    double adjust(BatchedRenewalSchedule item, double value);
}
