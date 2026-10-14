package com.acme.finance.investor.fund.tier;

public final class GlobalFundVariances {
    private GlobalFundVariances() {}

    /** Starts a global fund variance in status proposed. */
    public static GlobalFundVariance newGlobalFundVariance(String code, String name) {
        return new GlobalFundVariance(code, name, "", 0, 0, 0.0, 0, GlobalFundVarianceStatus.PROPOSED);
    }
}
