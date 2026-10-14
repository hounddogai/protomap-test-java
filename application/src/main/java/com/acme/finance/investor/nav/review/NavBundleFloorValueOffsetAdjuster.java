package com.acme.finance.investor.nav.review;

public record NavBundleFloorValueOffsetAdjuster(double weight) implements NavBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(NavBundle item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
