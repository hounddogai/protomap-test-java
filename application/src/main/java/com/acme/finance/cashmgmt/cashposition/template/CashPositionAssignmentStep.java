package com.acme.finance.cashmgmt.cashposition.template;

/** One step of the cash position assignment calculation. */
public interface CashPositionAssignmentStep {
    String describe();

    double adjust(CashPositionAssignment item, double value);
}
