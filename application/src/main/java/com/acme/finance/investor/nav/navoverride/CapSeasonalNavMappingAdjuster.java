package com.acme.finance.investor.nav.navoverride;

public record CapSeasonalNavMappingAdjuster(double cap) implements SeasonalNavMappingAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(SeasonalNavMapping item, double value) {
        return Math.min(value, cap);
    }
}
