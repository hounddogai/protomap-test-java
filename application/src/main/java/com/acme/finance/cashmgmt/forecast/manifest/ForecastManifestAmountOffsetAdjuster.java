package com.acme.finance.cashmgmt.forecast.manifest;

public record ForecastManifestAmountOffsetAdjuster(double weight) implements ForecastManifestModifier {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(ForecastManifest item, double value) {
        return value + item.getAmount() * weight;
    }
}
