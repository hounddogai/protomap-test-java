package com.acme.finance.revrec.performanceobligation.template;

public record CapPerformanceObligationTemplateAdjuster(double cap) implements PerformanceObligationTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PerformanceObligationTemplate item, double value) {
        return Math.min(value, cap);
    }
}
