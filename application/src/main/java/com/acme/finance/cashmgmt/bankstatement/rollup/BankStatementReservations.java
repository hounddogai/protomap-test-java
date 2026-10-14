package com.acme.finance.cashmgmt.bankstatement.rollup;

public final class BankStatementReservations {
    private BankStatementReservations() {}

    /** Starts a bank statement reservation in status draft. */
    public static BankStatementReservation newBankStatementReservation(String code, String title) {
        return new BankStatementReservation(
                code,
                title,
                0,
                "",
                "",
                "",
                0.0,
                0,
                false,
                0.0,
                false,
                BankStatementReservationStatus.DRAFT);
    }
}
