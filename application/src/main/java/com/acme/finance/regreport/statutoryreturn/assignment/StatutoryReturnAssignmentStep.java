package com.acme.finance.regreport.statutoryreturn.assignment;

/** One step of the statutory return assignment calculation. */
public interface StatutoryReturnAssignmentStep {
    String describe();

    double adjust(StatutoryReturnAssignment item, double value);
}
