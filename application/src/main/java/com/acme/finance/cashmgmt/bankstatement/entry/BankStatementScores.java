package com.acme.finance.cashmgmt.bankstatement.entry;

import java.util.HashMap;

public final class BankStatementScores {
    private BankStatementScores() {}

    /** Starts a bank statement score in status created. */
    public static BankStatementScore newBankStatementScore(String code, String name) {
        return new BankStatementScore(
                code,
                name,
                new HashMap<>(),
                0.0,
                "",
                "",
                0,
                "",
                "",
                BankStatementScoreStatus.CREATED);
    }
}
