package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredNavOverrideAdjuster(double step) implements TieredNavOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredNavOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
