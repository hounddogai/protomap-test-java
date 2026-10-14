package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalAllocationBundleAdjuster(double step) implements SeasonalAllocationBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalAllocationBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
