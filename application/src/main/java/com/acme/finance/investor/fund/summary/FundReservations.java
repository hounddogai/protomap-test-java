package com.acme.finance.investor.fund.summary;

public final class FundReservations {
    private FundReservations() {}

    /** Starts a fund reservation in status requested. */
    public static FundReservation newFundReservation(String code, String name) {
        return new FundReservation(code, name, "", "", 0.0, 0.0, 0, "", 0.0, FundReservationStatus.REQUESTED);
    }
}
