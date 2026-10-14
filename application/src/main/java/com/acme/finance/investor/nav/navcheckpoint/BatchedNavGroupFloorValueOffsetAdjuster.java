package com.acme.finance.investor.nav.navcheckpoint;

public record BatchedNavGroupFloorValueOffsetAdjuster(double weight) implements BatchedNavGroupFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(BatchedNavGroup item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
