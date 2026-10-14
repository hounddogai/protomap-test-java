package com.acme.finance.investor.nav.navoverride;

public record PercentSeasonalNavMappingAdjuster(double percent) implements SeasonalNavMappingAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalNavMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
