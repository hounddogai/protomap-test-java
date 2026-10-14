package com.acme.finance.fpna.driver.proposal;

public record TieredDriverWindowMaximumOffsetAdjuster(double weight) implements TieredDriverWindowStep {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(TieredDriverWindow item, double value) {
        return value + item.getMaximum() * weight;
    }
}
