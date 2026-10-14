package com.acme.finance.investor.fund.recorditem;

public final class FundThresholds {
    private FundThresholds() {}

    /** Starts a fund threshold in status idle. */
    public static FundThreshold newFundThreshold(String code, String title) {
        return new FundThreshold(code, title, 0, 0, 0, "", 0.0, 0.0, "", FundThresholdStatus.IDLE);
    }
}
