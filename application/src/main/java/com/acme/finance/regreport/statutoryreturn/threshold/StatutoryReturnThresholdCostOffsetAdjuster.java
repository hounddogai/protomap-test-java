package com.acme.finance.regreport.statutoryreturn.threshold;

public record StatutoryReturnThresholdCostOffsetAdjuster(double weight) implements StatutoryReturnThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnThreshold item, double value) {
        return value + item.getCost() * weight;
    }
}
