package com.acme.finance.fpna.allocation.rollup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredAllocationRollupAdjuster(double step) implements TieredAllocationRollupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredAllocationRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
