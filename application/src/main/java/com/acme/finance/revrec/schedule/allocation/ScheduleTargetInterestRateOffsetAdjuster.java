package com.acme.finance.revrec.schedule.allocation;

public record ScheduleTargetInterestRateOffsetAdjuster(double weight) implements ScheduleTargetModifier {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(ScheduleTarget item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
