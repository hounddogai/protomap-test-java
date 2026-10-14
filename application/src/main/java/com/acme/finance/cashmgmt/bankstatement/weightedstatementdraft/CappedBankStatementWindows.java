package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

public final class CappedBankStatementWindows {
    private CappedBankStatementWindows() {}

    /** Starts a capped bank statement window in status new. */
    public static CappedBankStatementWindow newCappedBankStatementWindow(String code, String name) {
        return new CappedBankStatementWindow(code, name, 0, "", "", 0, 0.0, 0, CappedBankStatementWindowStatus.NEW);
    }
}
