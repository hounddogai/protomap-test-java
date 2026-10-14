package com.acme.finance.spendctl.receipt.baseline;

public final class LegacyReceiptReservations {
    private LegacyReceiptReservations() {}

    /** Starts a legacy receipt reservation in status requested. */
    public static LegacyReceiptReservation newLegacyReceiptReservation(String code, String label) {
        return new LegacyReceiptReservation(code, label, "", 0.0, 0.0, LegacyReceiptReservationStatus.REQUESTED);
    }
}
