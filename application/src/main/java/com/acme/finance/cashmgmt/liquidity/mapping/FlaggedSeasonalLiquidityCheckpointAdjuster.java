package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalLiquidityCheckpointAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalLiquidityCheckpointStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalLiquidityCheckpoint item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
