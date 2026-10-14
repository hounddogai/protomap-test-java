package com.acme.finance.investor.fund.metric;

public final class FundVariances {
    private FundVariances() {}

    /** Starts a fund variance in status new. */
    public static FundVariance newFundVariance(String code, String name) {
        return new FundVariance(code, name, 0.0, "", 0, "", 0.0, 0, 0.0, 0.0, false, FundVarianceStatus.NEW);
    }
}
