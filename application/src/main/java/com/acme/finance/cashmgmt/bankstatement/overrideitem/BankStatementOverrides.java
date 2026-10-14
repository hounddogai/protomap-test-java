package com.acme.finance.cashmgmt.bankstatement.overrideitem;

public final class BankStatementOverrides {
    private BankStatementOverrides() {}

    /** Starts a bank statement override in status open. */
    public static BankStatementOverride newBankStatementOverride(String code, String name) {
        return new BankStatementOverride(code, name, 0.0, 0.0, "", BankStatementOverrideStatus.OPEN);
    }
}
