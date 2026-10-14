package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionEntryAdjuster(double step) implements DistributionEntryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
