package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedRightOfUseDraftAdjuster(double step) implements WeightedRightOfUseDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedRightOfUseDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
