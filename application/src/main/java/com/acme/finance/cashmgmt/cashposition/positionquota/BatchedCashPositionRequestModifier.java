package com.acme.finance.cashmgmt.cashposition.positionquota;

/** One step of the batched cash position request calculation. */
public interface BatchedCashPositionRequestModifier {
    String describe();

    double adjust(BatchedCashPositionRequest item, double value);
}
