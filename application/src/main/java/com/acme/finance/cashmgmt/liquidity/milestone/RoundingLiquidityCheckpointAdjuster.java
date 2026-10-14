package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLiquidityCheckpointAdjuster(double step) implements LiquidityCheckpointFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LiquidityCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
