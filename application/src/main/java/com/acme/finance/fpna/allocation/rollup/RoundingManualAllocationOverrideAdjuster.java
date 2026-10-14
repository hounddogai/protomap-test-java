package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualAllocationOverrideAdjuster(double step) implements ManualAllocationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualAllocationOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
