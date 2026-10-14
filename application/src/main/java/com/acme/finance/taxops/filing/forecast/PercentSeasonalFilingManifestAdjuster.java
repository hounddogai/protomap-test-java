package com.acme.finance.taxops.filing.forecast;

public record PercentSeasonalFilingManifestAdjuster(double percent) implements SeasonalFilingManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalFilingManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
