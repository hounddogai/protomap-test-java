package com.acme.finance.investor.fund.mapping;

public final class FundTiers {
    private FundTiers() {}

    /** Starts a fund tier in status new. */
    public static FundTier newFundTier(String code, String title) {
        return new FundTier(code, title, "", 0, 0.0, 0.0, "", 0, 0, 0.0, 0, FundTierStatus.NEW);
    }
}
