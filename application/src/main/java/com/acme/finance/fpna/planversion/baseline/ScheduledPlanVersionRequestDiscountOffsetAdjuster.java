package com.acme.finance.fpna.planversion.baseline;

public record ScheduledPlanVersionRequestDiscountOffsetAdjuster(
        double weight) implements ScheduledPlanVersionRequestFactor {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(ScheduledPlanVersionRequest item, double value) {
        return value + item.getDiscount() * weight;
    }
}
