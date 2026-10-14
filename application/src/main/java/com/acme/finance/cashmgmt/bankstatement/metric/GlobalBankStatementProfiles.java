package com.acme.finance.cashmgmt.bankstatement.metric;

public final class GlobalBankStatementProfiles {
    private GlobalBankStatementProfiles() {}

    /** Starts a global bank statement profile in status open. */
    public static GlobalBankStatementProfile newGlobalBankStatementProfile(String code, String title) {
        return new GlobalBankStatementProfile(code, title, 0, "", 0, GlobalBankStatementProfileStatus.OPEN);
    }
}
