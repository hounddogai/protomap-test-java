package com.acme.finance.cashmgmt.bankstatement.audit;

public final class SeasonalBankStatementReservations {
    private SeasonalBankStatementReservations() {}

    /** Starts a seasonal bank statement reservation in status idle. */
    public static SeasonalBankStatementReservation newSeasonalBankStatementReservation(String code, String title) {
        return new SeasonalBankStatementReservation(
                code,
                title,
                0.0,
                "",
                "",
                0,
                0.0,
                "",
                SeasonalBankStatementReservationStatus.IDLE);
    }
}
