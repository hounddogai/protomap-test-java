package com.acme.finance.revrec.performanceobligation.allocation;

public record RollingPerformanceObligationThresholdDiscountOffsetAdjuster(
        double weight) implements RollingPerformanceObligationThresholdModifier {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(RollingPerformanceObligationThreshold item, double value) {
        return value + item.getDiscount() * weight;
    }
}
