package com.acme.finance.cashmgmt.cashposition.quota;

/** One step of the default cash position assignment calculation. */
public interface DefaultCashPositionAssignmentModifier {
    String describe();

    double adjust(DefaultCashPositionAssignment item, double value);
}
