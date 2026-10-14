package com.acme.finance.closeops.periodclose.allocation;

public record WeightedPeriodCloseAllocationBookingDateOffsetAdjuster(
        double weight) implements WeightedPeriodCloseAllocationFactor {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(WeightedPeriodCloseAllocation item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
