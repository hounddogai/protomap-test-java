package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackDistributionManifestAdjuster(double step) implements FallbackDistributionManifestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackDistributionManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
