package com.acme.finance.revrec.performanceobligation.template;

public record PerformanceObligationTemplateQuantityOffsetAdjuster(
        double weight) implements PerformanceObligationTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationTemplate item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
