package com.acme.finance.regreport.filing.ledger;

public final class PrimaryFilingScores {
    private PrimaryFilingScores() {}

    /** Starts a primary filing score in status created. */
    public static PrimaryFilingScore newPrimaryFilingScore(String code, String name) {
        return new PrimaryFilingScore(code, name, false, 0, "", PrimaryFilingScoreStatus.CREATED);
    }
}
