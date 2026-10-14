package com.acme.finance.leasing.remeasurement.rollup;

public record RemeasurementScheduleApprovalLimitOffsetAdjuster(double weight) implements RemeasurementScheduleModifier {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(RemeasurementSchedule item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
