package com.acme.finance.leasing.lease.bundle;

public record SeasonalLeaseScheduleGraceDaysOffsetAdjuster(double weight) implements SeasonalLeaseScheduleModifier {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(SeasonalLeaseSchedule item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
