package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavBundleAdjuster(double step) implements NavBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
