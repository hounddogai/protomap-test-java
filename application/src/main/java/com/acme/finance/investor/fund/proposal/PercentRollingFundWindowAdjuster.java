package com.acme.finance.investor.fund.proposal;

public record PercentRollingFundWindowAdjuster(double percent) implements RollingFundWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingFundWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
