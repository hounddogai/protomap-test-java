package com.acme.finance.revrec.schedule.item;

public record TieredScheduleMilestoneBookingDateOffsetAdjuster(
        double weight) implements TieredScheduleMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(TieredScheduleMilestone item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
