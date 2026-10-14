package com.acme.finance.cashmgmt.bankstatement.statementoverride;

public final class BankStatementRequests {
    private BankStatementRequests() {}

    /** Starts a bank statement request in status created. */
    public static BankStatementRequest newBankStatementRequest(String code, String label) {
        return new BankStatementRequest(
                code,
                label,
                0,
                0,
                "",
                false,
                "",
                "",
                0,
                0.0,
                0,
                BankStatementRequestStatus.CREATED);
    }
}
