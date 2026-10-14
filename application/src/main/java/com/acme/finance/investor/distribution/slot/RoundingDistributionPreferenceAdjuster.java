package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDistributionPreferenceAdjuster(double step) implements DistributionPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DistributionPreference item, double value) {
        return Numbers.roundTo(value, step);
    }
}
