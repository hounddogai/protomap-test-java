package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyDistributionEstimateAdjuster(double step) implements LegacyDistributionEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyDistributionEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
