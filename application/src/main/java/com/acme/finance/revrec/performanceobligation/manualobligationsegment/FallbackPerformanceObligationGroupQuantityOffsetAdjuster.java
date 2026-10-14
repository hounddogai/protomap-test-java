package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public record FallbackPerformanceObligationGroupQuantityOffsetAdjuster(
        double weight) implements FallbackPerformanceObligationGroupModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(FallbackPerformanceObligationGroup item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
