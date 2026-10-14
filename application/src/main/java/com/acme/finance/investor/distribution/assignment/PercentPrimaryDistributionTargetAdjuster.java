package com.acme.finance.investor.distribution.assignment;

public record PercentPrimaryDistributionTargetAdjuster(double percent) implements PrimaryDistributionTargetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryDistributionTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
