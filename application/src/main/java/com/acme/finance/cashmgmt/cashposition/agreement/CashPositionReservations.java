package com.acme.finance.cashmgmt.cashposition.agreement;

public final class CashPositionReservations {
    private CashPositionReservations() {}

    /** Starts a cash position reservation in status draft. */
    public static CashPositionReservation newCashPositionReservation(String code, String title) {
        return new CashPositionReservation(code, title, "", 0.0, 0, CashPositionReservationStatus.DRAFT);
    }
}
