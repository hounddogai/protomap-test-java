package com.acme.finance.cashmgmt.pool.score;

public record MinimumPoolManifestAdjuster(double minimum) implements PoolManifestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PoolManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
