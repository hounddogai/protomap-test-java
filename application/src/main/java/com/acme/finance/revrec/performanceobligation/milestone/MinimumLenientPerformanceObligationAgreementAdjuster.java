package com.acme.finance.revrec.performanceobligation.milestone;

public record MinimumLenientPerformanceObligationAgreementAdjuster(
        double minimum) implements LenientPerformanceObligationAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientPerformanceObligationAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
