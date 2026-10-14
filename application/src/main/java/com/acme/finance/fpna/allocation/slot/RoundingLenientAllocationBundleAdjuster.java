package com.acme.finance.fpna.allocation.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientAllocationBundleAdjuster(double step) implements LenientAllocationBundleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientAllocationBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
