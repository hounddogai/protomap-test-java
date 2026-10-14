package com.acme.finance.revrec.performanceobligation.obligationentry;

public record PerformanceObligationExceptionExpiresAtOffsetAdjuster(
        double weight) implements PerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationException item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
