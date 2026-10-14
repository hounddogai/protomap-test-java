package com.acme.finance.cashmgmt.cashposition.draft;

/** One step of the lenient cash position plan calculation. */
public interface LenientCashPositionPlanFactor {
    String describe();

    double adjust(LenientCashPositionPlan item, double value);
}
