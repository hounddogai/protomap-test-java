package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalNavGroupAdjuster(double step) implements SeasonalNavGroupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalNavGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
