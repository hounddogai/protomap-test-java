package com.acme.finance.cashmgmt.cashposition.reservation;

/** One step of the adaptive cash position request calculation. */
public interface AdaptiveCashPositionRequestFactor {
    String describe();

    double adjust(AdaptiveCashPositionRequest item, double value);
}
