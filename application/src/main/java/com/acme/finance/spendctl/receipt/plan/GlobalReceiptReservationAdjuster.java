package com.acme.finance.spendctl.receipt.plan;

/** One step of the global receipt reservation calculation. */
public interface GlobalReceiptReservationAdjuster {
    String describe();

    double adjust(GlobalReceiptReservation item, double value);
}
