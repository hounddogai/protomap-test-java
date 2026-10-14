package com.acme.finance.investor.nav.navoverride;

public record SeasonalNavMappingStartsAtOffsetAdjuster(double weight) implements SeasonalNavMappingAdjuster {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(SeasonalNavMapping item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
