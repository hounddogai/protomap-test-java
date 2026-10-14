package com.acme.finance.spendctl.spendlimit.request;

public final class SpendLimitReservations {
    private SpendLimitReservations() {}

    /** Starts a spend limit reservation in status idle. */
    public static SpendLimitReservation newSpendLimitReservation(String code, String title) {
        return new SpendLimitReservation(code, title, "", "", 0.0, false, 0.0, SpendLimitReservationStatus.IDLE);
    }
}
