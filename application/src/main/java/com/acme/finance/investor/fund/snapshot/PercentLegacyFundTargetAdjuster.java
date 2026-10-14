package com.acme.finance.investor.fund.snapshot;

public record PercentLegacyFundTargetAdjuster(double percent) implements LegacyFundTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyFundTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
