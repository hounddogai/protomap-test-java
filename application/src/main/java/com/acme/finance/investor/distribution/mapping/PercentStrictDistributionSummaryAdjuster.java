package com.acme.finance.investor.distribution.mapping;

public record PercentStrictDistributionSummaryAdjuster(double percent) implements StrictDistributionSummaryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictDistributionSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
