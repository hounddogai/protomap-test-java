package com.acme.finance.leasing.amortization.cycle;

public final class CappedAmortizationReservations {
    private CappedAmortizationReservations() {}

    /** Starts a capped amortization reservation in status created. */
    public static CappedAmortizationReservation newCappedAmortizationReservation(String code, String label) {
        return new CappedAmortizationReservation(
                code,
                label,
                0,
                0.0,
                0.0,
                0,
                "",
                "",
                false,
                0,
                "",
                CappedAmortizationReservationStatus.CREATED);
    }
}
