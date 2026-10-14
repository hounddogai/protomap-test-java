package com.acme.finance.fpna.headcountplan.batch;

public record HeadcountPlanEstimateBookingDateOffsetAdjuster(double weight) implements HeadcountPlanEstimateModifier {
    @Override
    public String describe() {
        return String.format("plus booking date times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanEstimate item, double value) {
        return value + (double) item.getBookingDate() * weight;
    }
}
