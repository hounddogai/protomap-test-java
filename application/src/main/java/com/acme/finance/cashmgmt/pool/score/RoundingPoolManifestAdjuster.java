package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPoolManifestAdjuster(double step) implements PoolManifestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PoolManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
