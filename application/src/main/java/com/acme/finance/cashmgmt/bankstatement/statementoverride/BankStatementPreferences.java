package com.acme.finance.cashmgmt.bankstatement.statementoverride;

public final class BankStatementPreferences {
    private BankStatementPreferences() {}

    /** Starts a bank statement preference in status proposed. */
    public static BankStatementPreference newBankStatementPreference(String code, String label) {
        return new BankStatementPreference(code, label, 0.0, "", 0, 0.0, "", 0, BankStatementPreferenceStatus.PROPOSED);
    }
}
