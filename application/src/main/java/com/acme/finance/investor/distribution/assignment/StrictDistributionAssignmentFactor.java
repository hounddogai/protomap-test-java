package com.acme.finance.investor.distribution.assignment;

/** One step of the strict distribution assignment calculation. */
public interface StrictDistributionAssignmentFactor {
    String describe();

    double adjust(StrictDistributionAssignment item, double value);
}
