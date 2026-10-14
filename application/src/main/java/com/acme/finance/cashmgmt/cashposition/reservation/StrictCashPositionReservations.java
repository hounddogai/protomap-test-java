package com.acme.finance.cashmgmt.cashposition.reservation;

public final class StrictCashPositionReservations {
    private StrictCashPositionReservations() {}

    /** Starts a strict cash position reservation in status planned. */
    public static StrictCashPositionReservation newStrictCashPositionReservation(String code, String label) {
        return new StrictCashPositionReservation(
                code,
                label,
                0,
                false,
                "",
                0,
                StrictCashPositionReservationStatus.PLANNED);
    }
}
