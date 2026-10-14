package com.acme.finance.leasing.remeasurement.overrideitem;

public record ManualRemeasurementPolicySequenceOffsetAdjuster(
        double weight) implements ManualRemeasurementPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(ManualRemeasurementPolicy item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
