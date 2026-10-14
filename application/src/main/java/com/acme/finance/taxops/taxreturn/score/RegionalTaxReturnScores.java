package com.acme.finance.taxops.taxreturn.score;

public final class RegionalTaxReturnScores {
    private RegionalTaxReturnScores() {}

    /** Starts a regional tax return score in status new. */
    public static RegionalTaxReturnScore newRegionalTaxReturnScore(String code, String name) {
        return new RegionalTaxReturnScore(
                code,
                name,
                false,
                "",
                0.0,
                false,
                0,
                0,
                "",
                0.0,
                RegionalTaxReturnScoreStatus.NEW);
    }
}
