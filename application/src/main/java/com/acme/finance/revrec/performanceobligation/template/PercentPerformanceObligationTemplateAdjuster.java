package com.acme.finance.revrec.performanceobligation.template;

public record PercentPerformanceObligationTemplateAdjuster(
        double percent) implements PerformanceObligationTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PerformanceObligationTemplate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
