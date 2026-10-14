package com.acme.finance.regreport.statutoryreturn.estimate;

public record StatutoryReturnScheduleFloorValueOffsetAdjuster(
        double weight) implements StatutoryReturnScheduleModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnSchedule item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
