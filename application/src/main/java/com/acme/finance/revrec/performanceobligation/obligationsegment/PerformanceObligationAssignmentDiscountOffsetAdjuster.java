package com.acme.finance.revrec.performanceobligation.obligationsegment;

public record PerformanceObligationAssignmentDiscountOffsetAdjuster(
        double weight) implements PerformanceObligationAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationAssignment item, double value) {
        return value + item.getDiscount() * weight;
    }
}
