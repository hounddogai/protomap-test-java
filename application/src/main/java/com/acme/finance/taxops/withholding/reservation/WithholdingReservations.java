package com.acme.finance.taxops.withholding.reservation;

public final class WithholdingReservations {
    private WithholdingReservations() {}

    /** Starts a withholding reservation in status proposed. */
    public static WithholdingReservation newWithholdingReservation(String code, String name) {
        return new WithholdingReservation(code, name, false, 0, "", 0, 0, 0.0, WithholdingReservationStatus.PROPOSED);
    }
}
