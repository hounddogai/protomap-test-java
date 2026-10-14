package com.acme.finance.fpna.planversion.item;

public record PlanVersionItemBookingDateOffsetAdjuster(double weight) implements PlanVersionItemStep {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(PlanVersionItem item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
