package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavBaselineAdjuster(double step) implements NavBaselineModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
