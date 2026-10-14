package com.acme.finance.cashmgmt.sweep.target;

public record SweepTargetFloorValueOffsetAdjuster(double weight) implements SweepTargetModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(SweepTarget item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
