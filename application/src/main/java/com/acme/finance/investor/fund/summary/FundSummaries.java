package com.acme.finance.investor.fund.summary;

public final class FundSummaries {
    private FundSummaries() {}

    /** Starts a fund summary in status draft. */
    public static FundSummary newFundSummary(String code, String name) {
        return new FundSummary(code, name, "", 0.0, 0.0, 0.0, "", 0.0, 0, FundSummaryStatus.DRAFT);
    }
}
