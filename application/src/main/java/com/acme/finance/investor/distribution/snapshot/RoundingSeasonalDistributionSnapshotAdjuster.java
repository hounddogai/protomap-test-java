package com.acme.finance.investor.distribution.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalDistributionSnapshotAdjuster(double step) implements SeasonalDistributionSnapshotFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalDistributionSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
