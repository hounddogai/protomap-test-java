package com.acme.finance.leasing.remeasurement.rule;

public record ScheduledRemeasurementOverrideAmountOffsetAdjuster(
        double weight) implements ScheduledRemeasurementOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(ScheduledRemeasurementOverride item, double value) {
        return value + item.getAmount() * weight;
    }
}
