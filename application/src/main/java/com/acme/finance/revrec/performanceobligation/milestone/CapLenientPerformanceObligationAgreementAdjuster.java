package com.acme.finance.revrec.performanceobligation.milestone;

public record CapLenientPerformanceObligationAgreementAdjuster(
        double cap) implements LenientPerformanceObligationAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientPerformanceObligationAgreement item, double value) {
        return Math.min(value, cap);
    }
}
