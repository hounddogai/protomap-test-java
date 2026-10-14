package com.acme.finance.credit.creditline.profile;

/** One step of the default credit line assignment calculation. */
public interface DefaultCreditLineAssignmentStep {
    String describe();

    double adjust(DefaultCreditLineAssignment item, double value);
}
