package com.acme.finance.investor.fund.fundreservation;

public final class RegionalFundReservations {
    private RegionalFundReservations() {}

    /** Starts a regional fund reservation in status open. */
    public static RegionalFundReservation newRegionalFundReservation(String code, String name) {
        return new RegionalFundReservation(
                code,
                name,
                0,
                0,
                0,
                "",
                0,
                0,
                0.0,
                0.0,
                "",
                RegionalFundReservationStatus.OPEN);
    }
}
