package com.acme.finance.investor.distribution.distributionmanifest;

public record MinimumDistributionQuotaAdjuster(double minimum) implements DistributionQuotaStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DistributionQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
