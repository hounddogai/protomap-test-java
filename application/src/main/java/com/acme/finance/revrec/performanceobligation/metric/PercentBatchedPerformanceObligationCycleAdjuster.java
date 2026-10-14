package com.acme.finance.revrec.performanceobligation.metric;

public record PercentBatchedPerformanceObligationCycleAdjuster(
        double percent) implements BatchedPerformanceObligationCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedPerformanceObligationCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
