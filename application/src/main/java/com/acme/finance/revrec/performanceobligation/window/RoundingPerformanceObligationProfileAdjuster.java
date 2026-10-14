package com.acme.finance.revrec.performanceobligation.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPerformanceObligationProfileAdjuster(
        double step) implements PerformanceObligationProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PerformanceObligationProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
