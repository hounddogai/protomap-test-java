package com.acme.finance.credit.creditline.assignment;

/** One step of the weighted credit line assignment calculation. */
public interface WeightedCreditLineAssignmentStep {
    String describe();

    double adjust(WeightedCreditLineAssignment item, double value);
}
