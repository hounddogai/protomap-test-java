package com.acme.finance.investor.fund.fundreservation;

public record PercentRegionalFundMetricAdjuster(double percent) implements RegionalFundMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalFundMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
