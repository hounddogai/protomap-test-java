package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingEliminationRollupAdjuster(double step) implements RollingEliminationRollupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingEliminationRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
