package com.acme.finance.revrec.performanceobligation.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationAgreementAdjuster(
        double step) implements PerformanceObligationAgreementFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationAgreement item, double value) {
        return Numbers.roundTo(value, step);
    }
}
