package com.acme.finance.revrec.performanceobligation.obligationcycle;

public record PercentPerformanceObligationPolicyAdjuster(double percent) implements PerformanceObligationPolicyStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
