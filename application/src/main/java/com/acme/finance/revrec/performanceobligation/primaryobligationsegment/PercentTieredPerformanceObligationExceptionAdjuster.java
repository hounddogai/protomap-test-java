package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

public record PercentTieredPerformanceObligationExceptionAdjuster(
        double percent) implements TieredPerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredPerformanceObligationException item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
