package com.acme.finance.investor.fund.mapping;

public final class FundBaselines {
    private FundBaselines() {}

    /** Starts a fund baseline in status idle. */
    public static FundBaseline newFundBaseline(String code, String name) {
        return new FundBaseline(code, name, 0, "", 0.0, 0.0, "", false, "", 0.0, false, FundBaselineStatus.IDLE);
    }
}
