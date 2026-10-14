package com.acme.finance.cashmgmt.bankstatement.overrideitem;

public final class BankStatementBaselines {
    private BankStatementBaselines() {}

    /** Starts a bank statement baseline in status draft. */
    public static BankStatementBaseline newBankStatementBaseline(String code, String label) {
        return new BankStatementBaseline(code, label, 0.0, 0, 0, 0.0, "", 0, BankStatementBaselineStatus.DRAFT);
    }
}
