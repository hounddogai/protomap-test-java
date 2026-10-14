package com.acme.finance.investor.distribution.slot;

public record DistributionScheduleFloorValueOffsetAdjuster(double weight) implements DistributionScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(DistributionSchedule item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
