package com.acme.finance.investor.distribution.distributionmanifest;

public record PercentDistributionQuotaAdjuster(double percent) implements DistributionQuotaStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DistributionQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
