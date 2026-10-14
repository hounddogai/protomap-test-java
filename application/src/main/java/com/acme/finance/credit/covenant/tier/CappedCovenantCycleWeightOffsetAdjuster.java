package com.acme.finance.credit.covenant.tier;

public record CappedCovenantCycleWeightOffsetAdjuster(double weight) implements CappedCovenantCycleStep {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(CappedCovenantCycle item, double value) {
        return value + item.getWeight() * weight;
    }
}
