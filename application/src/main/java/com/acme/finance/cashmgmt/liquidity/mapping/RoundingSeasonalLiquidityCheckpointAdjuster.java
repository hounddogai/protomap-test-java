package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalLiquidityCheckpointAdjuster(double step) implements SeasonalLiquidityCheckpointStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalLiquidityCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
