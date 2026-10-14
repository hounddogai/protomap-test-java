package com.acme.finance.cashmgmt.forecast.manifest;

public record PercentForecastManifestAdjuster(double percent) implements ForecastManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ForecastManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
