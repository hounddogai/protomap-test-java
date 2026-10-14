package com.acme.finance.credit.covenant.covenanttarget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWeightedCovenantBatchAdjuster(double step) implements WeightedCovenantBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WeightedCovenantBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
