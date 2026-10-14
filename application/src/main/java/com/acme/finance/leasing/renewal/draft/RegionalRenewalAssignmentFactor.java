package com.acme.finance.leasing.renewal.draft;

/** One step of the regional renewal assignment calculation. */
public interface RegionalRenewalAssignmentFactor {
    String describe();

    double adjust(RegionalRenewalAssignment item, double value);
}
