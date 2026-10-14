package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;

public final class BankStatementTargets {
    private BankStatementTargets() {}

    /** Starts a bank statement target in status created. */
    public static BankStatementTarget newBankStatementTarget(String code, String name) {
        return new BankStatementTarget(
                code,
                name,
                0.0,
                "",
                0.0,
                new ArrayList<>(),
                "",
                0,
                0,
                0,
                0.0,
                BankStatementTargetStatus.CREATED);
    }
}
