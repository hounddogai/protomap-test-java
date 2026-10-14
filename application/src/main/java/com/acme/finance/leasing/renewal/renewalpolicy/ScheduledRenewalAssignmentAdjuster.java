package com.acme.finance.leasing.renewal.renewalpolicy;

/** One step of the scheduled renewal assignment calculation. */
public interface ScheduledRenewalAssignmentAdjuster {
    String describe();

    double adjust(ScheduledRenewalAssignment item, double value);
}
