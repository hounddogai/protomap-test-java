package com.acme.finance.spendctl.receipt.score;

public final class ReceiptReservations {
    private ReceiptReservations() {}

    /** Starts a receipt reservation in status requested. */
    public static ReceiptReservation newReceiptReservation(String code, String name) {
        return new ReceiptReservation(code, name, "", 0.0, 0.0, 0, 0.0, 0.0, ReceiptReservationStatus.REQUESTED);
    }
}
