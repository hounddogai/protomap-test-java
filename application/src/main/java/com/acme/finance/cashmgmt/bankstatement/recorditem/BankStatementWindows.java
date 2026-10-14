package com.acme.finance.cashmgmt.bankstatement.recorditem;

public final class BankStatementWindows {
    private BankStatementWindows() {}

    /** Starts a bank statement window in status new. */
    public static BankStatementWindow newBankStatementWindow(String code, String name) {
        return new BankStatementWindow(code, name, "", "", "", 0.0, BankStatementWindowStatus.NEW);
    }
}
