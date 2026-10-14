package com.acme.finance.regreport.statutoryreturn.entry;

public record RollingStatutoryReturnThresholdMinimumOffsetAdjuster(
        double weight) implements RollingStatutoryReturnThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(RollingStatutoryReturnThreshold item, double value) {
        return value + item.getMinimum() * weight;
    }
}
