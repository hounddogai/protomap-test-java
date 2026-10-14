package com.acme.finance.spendctl.receipt.baseline;

/** One step of the legacy receipt reservation calculation. */
public interface LegacyReceiptReservationStep {
    String describe();

    double adjust(LegacyReceiptReservation item, double value);
}
