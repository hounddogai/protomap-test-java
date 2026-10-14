package com.acme.finance.investor.fund.target;

public record PercentFundGroupAdjuster(double percent) implements FundGroupFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
