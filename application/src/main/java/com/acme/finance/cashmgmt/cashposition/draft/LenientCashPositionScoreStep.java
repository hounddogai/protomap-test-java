package com.acme.finance.cashmgmt.cashposition.draft;

/** One step of the lenient cash position score calculation. */
public interface LenientCashPositionScoreStep {
    String describe();

    double adjust(LenientCashPositionScore item, double value);
}
