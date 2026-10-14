package com.acme.finance.leasing.renewal.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedRenewalEntryAdjuster(double step) implements WeightedRenewalEntryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedRenewalEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
