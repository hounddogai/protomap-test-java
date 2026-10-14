package com.acme.finance.spendctl.receipt.quota;

/** One step of the rolling receipt reservation calculation. */
public interface RollingReceiptReservationStep {
    String describe();

    double adjust(RollingReceiptReservation item, double value);
}
