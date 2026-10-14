package com.acme.finance.taxops.filing.forecast;

public record SeasonalFilingManifestDurationMinutesOffsetAdjuster(
        double weight) implements SeasonalFilingManifestModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(SeasonalFilingManifest item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
