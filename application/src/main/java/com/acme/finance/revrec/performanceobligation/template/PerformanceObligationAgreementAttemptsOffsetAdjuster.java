package com.acme.finance.revrec.performanceobligation.template;

public record PerformanceObligationAgreementAttemptsOffsetAdjuster(
        double weight) implements PerformanceObligationAgreementFactor {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(PerformanceObligationAgreement item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
