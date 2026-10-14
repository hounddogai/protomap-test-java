package com.acme.finance.credit.creditline.lineassignment;

/** One step of the lenient credit line assignment calculation. */
public interface LenientCreditLineAssignmentFactor {
    String describe();

    double adjust(LenientCreditLineAssignment item, double value);
}
