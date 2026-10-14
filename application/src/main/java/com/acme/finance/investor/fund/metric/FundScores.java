package com.acme.finance.investor.fund.metric;

public final class FundScores {
    private FundScores() {}

    /** Starts a fund score in status planned. */
    public static FundScore newFundScore(String code, String title) {
        return new FundScore(code, title, "", 0, "", "", FundScoreStatus.PLANNED);
    }
}
