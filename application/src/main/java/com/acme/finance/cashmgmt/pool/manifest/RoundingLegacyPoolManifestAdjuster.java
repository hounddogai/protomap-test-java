package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacyPoolManifestAdjuster(double step) implements LegacyPoolManifestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacyPoolManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
