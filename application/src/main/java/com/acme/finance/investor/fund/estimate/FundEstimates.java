package com.acme.finance.investor.fund.estimate;

public final class FundEstimates {
    private FundEstimates() {}

    /** Starts a fund estimate in status new. */
    public static FundEstimate newFundEstimate(String code, String name) {
        return new FundEstimate(code, name, 0, "", 0, FundEstimateStatus.NEW);
    }
}
