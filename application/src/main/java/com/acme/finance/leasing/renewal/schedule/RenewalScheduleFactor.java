package com.acme.finance.leasing.renewal.schedule;

/** One step of the renewal schedule calculation. */
public interface RenewalScheduleFactor {
    String describe();

    double adjust(RenewalSchedule item, double value);
}
