package com.acme.finance.revrec.performanceobligation.window;

public record PercentPerformanceObligationWindowAdjuster(double percent) implements PerformanceObligationWindowStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationWindow item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
