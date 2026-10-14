package com.acme.finance.revrec.performanceobligation.milestone;

public record LenientPerformanceObligationAgreementRevisionOffsetAdjuster(
        double weight) implements LenientPerformanceObligationAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(LenientPerformanceObligationAgreement item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
