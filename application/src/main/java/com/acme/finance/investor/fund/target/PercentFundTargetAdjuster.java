package com.acme.finance.investor.fund.target;

public record PercentFundTargetAdjuster(double percent) implements FundTargetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
