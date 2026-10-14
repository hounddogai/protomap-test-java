package com.acme.finance.revrec.performanceobligation.segment;

public record PercentPerformanceObligationTierAdjuster(double percent) implements PerformanceObligationTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationTier item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
