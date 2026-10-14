package com.acme.finance.cashmgmt.forecast.manifest;

public record MinimumForecastManifestAdjuster(double minimum) implements ForecastManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
