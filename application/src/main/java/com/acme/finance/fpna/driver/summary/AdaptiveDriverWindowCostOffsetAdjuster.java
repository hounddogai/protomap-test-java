package com.acme.finance.fpna.driver.summary;

public record AdaptiveDriverWindowCostOffsetAdjuster(double weight) implements AdaptiveDriverWindowAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(AdaptiveDriverWindow item, double value) {
        return value + item.getCost() * weight;
    }
}
