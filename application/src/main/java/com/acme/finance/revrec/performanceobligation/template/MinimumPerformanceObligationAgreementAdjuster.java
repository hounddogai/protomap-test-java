package com.acme.finance.revrec.performanceobligation.template;

public record MinimumPerformanceObligationAgreementAdjuster(
        double minimum) implements PerformanceObligationAgreementFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PerformanceObligationAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
