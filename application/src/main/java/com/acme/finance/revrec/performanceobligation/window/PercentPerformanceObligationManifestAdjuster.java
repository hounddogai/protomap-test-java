package com.acme.finance.revrec.performanceobligation.window;

public record PercentPerformanceObligationManifestAdjuster(
        double percent) implements PerformanceObligationManifestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
