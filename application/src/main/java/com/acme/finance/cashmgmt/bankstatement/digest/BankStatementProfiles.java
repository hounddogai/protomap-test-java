package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.HashMap;

public final class BankStatementProfiles {
    private BankStatementProfiles() {}

    /** Starts a bank statement profile in status requested. */
    public static BankStatementProfile newBankStatementProfile(String code, String title) {
        return new BankStatementProfile(
                code,
                title,
                0,
                new HashMap<>(),
                "",
                0,
                0.0,
                0,
                BankStatementProfileStatus.REQUESTED);
    }
}
