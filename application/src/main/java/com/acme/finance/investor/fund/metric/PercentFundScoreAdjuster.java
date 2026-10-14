package com.acme.finance.investor.fund.metric;

public record PercentFundScoreAdjuster(double percent) implements FundScoreStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
