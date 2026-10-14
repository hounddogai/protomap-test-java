package com.acme.finance.revrec.performanceobligation.exception;

public record GlobalPerformanceObligationExceptionTaxRateOffsetAdjuster(
        double weight) implements GlobalPerformanceObligationExceptionModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(GlobalPerformanceObligationException item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
