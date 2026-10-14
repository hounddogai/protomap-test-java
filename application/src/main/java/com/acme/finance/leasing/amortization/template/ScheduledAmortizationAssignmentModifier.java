package com.acme.finance.leasing.amortization.template;

/** One step of the scheduled amortization assignment calculation. */
public interface ScheduledAmortizationAssignmentModifier {
    String describe();

    double adjust(ScheduledAmortizationAssignment item, double value);
}
