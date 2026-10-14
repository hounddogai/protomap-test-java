package com.acme.finance.credit.covenant.template;

/** One step of the covenant assignment calculation. */
public interface CovenantAssignmentAdjuster {
    String describe();

    double adjust(CovenantAssignment item, double value);
}
