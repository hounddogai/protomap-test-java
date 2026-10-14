package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.List;

public record TieredLenientPerformanceObligationAgreementAdjuster(
        List<Double> bounds,
        List<Double> rates) implements LenientPerformanceObligationAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(LenientPerformanceObligationAgreement item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
