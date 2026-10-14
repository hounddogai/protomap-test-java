package com.acme.finance.credit.creditline.lineplan;

/** One step of the credit line assignment calculation. */
public interface CreditLineAssignmentFactor {
    String describe();

    double adjust(CreditLineAssignment item, double value);
}
