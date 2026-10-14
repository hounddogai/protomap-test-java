package com.acme.finance.fpna.headcountplan.metric;

public record PendingHeadcountPlanMetricQuantityOffsetAdjuster(
        double weight) implements PendingHeadcountPlanMetricFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PendingHeadcountPlanMetric item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
