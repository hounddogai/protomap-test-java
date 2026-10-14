package com.acme.finance.investor.fund.metric;

public record PercentFundVarianceAdjuster(double percent) implements FundVarianceStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
