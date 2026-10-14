package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionQuotaAdjuster(double step) implements DistributionQuotaStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
