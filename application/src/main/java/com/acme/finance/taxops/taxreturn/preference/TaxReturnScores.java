package com.acme.finance.taxops.taxreturn.preference;

public final class TaxReturnScores {
    private TaxReturnScores() {}

    /** Starts a tax return score in status idle. */
    public static TaxReturnScore newTaxReturnScore(String code, String name) {
        return new TaxReturnScore(code, name, "", 0.0, 0.0, TaxReturnScoreStatus.IDLE);
    }
}
