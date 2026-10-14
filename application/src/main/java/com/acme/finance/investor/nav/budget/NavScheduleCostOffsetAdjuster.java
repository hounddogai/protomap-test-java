package com.acme.finance.investor.nav.budget;

public record NavScheduleCostOffsetAdjuster(double weight) implements NavScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(NavSchedule item, double value) {
        return value + item.getCost() * weight;
    }
}
