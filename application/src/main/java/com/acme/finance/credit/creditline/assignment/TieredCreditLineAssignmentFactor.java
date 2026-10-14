package com.acme.finance.credit.creditline.assignment;

/** One step of the tiered credit line assignment calculation. */
public interface TieredCreditLineAssignmentFactor {
    String describe();

    double adjust(TieredCreditLineAssignment item, double value);
}
