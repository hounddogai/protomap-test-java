package com.acme.finance.investor.fund.claim;

public record PercentFundClaimAdjuster(double percent) implements FundClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
