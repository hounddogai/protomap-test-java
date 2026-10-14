package com.acme.finance.cashmgmt.forecast.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingForecastManifestAdjuster(double step) implements ForecastManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ForecastManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
