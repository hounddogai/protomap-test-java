package com.acme.finance.cashmgmt.bankstatement.variance;

public final class BankStatementTiers {
    private BankStatementTiers() {}

    /** Starts a bank statement tier in status proposed. */
    public static BankStatementTier newBankStatementTier(String code, String title) {
        return new BankStatementTier(code, title, "", 0, false, 0, 0.0, 0, BankStatementTierStatus.PROPOSED);
    }
}
