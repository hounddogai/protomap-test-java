package com.acme.finance.closeops.periodclose.rule;

/** One step of the period close assignment calculation. */
public interface PeriodCloseAssignmentModifier {
    String describe();

    double adjust(PeriodCloseAssignment item, double value);
}
