package com.acme.finance.cashmgmt.bankstatement.snapshot;

public final class BankStatementExceptions {
    private BankStatementExceptions() {}

    /** Starts a bank statement exception in status draft. */
    public static BankStatementException newBankStatementException(String code, String title) {
        return new BankStatementException(
                code,
                title,
                false,
                "",
                0.0,
                "",
                "",
                "",
                "",
                BankStatementExceptionStatus.DRAFT);
    }
}
