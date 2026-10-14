package com.acme.finance.cashmgmt.bankstatement.rollup;

public final class BankStatementRollups {
    private BankStatementRollups() {}

    /** Starts a bank statement rollup in status new. */
    public static BankStatementRollup newBankStatementRollup(String code, String label) {
        return new BankStatementRollup(code, label, "", "", 0, "", 0, "", BankStatementRollupStatus.NEW);
    }
}
