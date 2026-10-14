package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavOverrideAdjuster(double step) implements NavOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
