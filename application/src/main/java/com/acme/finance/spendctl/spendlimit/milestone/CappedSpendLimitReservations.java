package com.acme.finance.spendctl.spendlimit.milestone;

public final class CappedSpendLimitReservations {
    private CappedSpendLimitReservations() {}

    /** Starts a capped spend limit reservation in status created. */
    public static CappedSpendLimitReservation newCappedSpendLimitReservation(String code, String title) {
        return new CappedSpendLimitReservation(
                code,
                title,
                0,
                0.0,
                "",
                0.0,
                0.0,
                "",
                CappedSpendLimitReservationStatus.CREATED);
    }
}
