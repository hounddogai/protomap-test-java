package com.acme.finance.fpna.allocation.allocationoverride;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredAllocationOverrideAdjuster(double step) implements TieredAllocationOverrideModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredAllocationOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
