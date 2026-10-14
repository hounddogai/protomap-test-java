package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavEstimateAdjuster(double step) implements NavEstimateModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
