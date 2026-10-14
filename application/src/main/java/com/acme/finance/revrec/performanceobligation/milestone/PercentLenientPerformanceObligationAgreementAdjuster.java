package com.acme.finance.revrec.performanceobligation.milestone;

public record PercentLenientPerformanceObligationAgreementAdjuster(
        double percent) implements LenientPerformanceObligationAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientPerformanceObligationAgreement item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
