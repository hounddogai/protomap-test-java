package com.acme.finance.spendctl.receipt.quota;

import java.util.HashMap;

public final class RollingReceiptReservations {
    private RollingReceiptReservations() {}

    /** Starts a rolling receipt reservation in status new. */
    public static RollingReceiptReservation newRollingReceiptReservation(String code, String title) {
        return new RollingReceiptReservation(
                code,
                title,
                "",
                0.0,
                new HashMap<>(),
                false,
                RollingReceiptReservationStatus.NEW);
    }
}
