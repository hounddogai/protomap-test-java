package com.acme.finance.leasing.amortization.notice;

/** One step of the amortization assignment calculation. */
public interface AmortizationAssignmentFactor {
    String describe();

    double adjust(AmortizationAssignment item, double value);
}
