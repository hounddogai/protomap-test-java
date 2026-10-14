package com.acme.finance.cashmgmt.cashposition.target;

/** One step of the lenient cash position target calculation. */
public interface LenientCashPositionTargetAdjuster {
    String describe();

    double adjust(LenientCashPositionTarget item, double value);
}
