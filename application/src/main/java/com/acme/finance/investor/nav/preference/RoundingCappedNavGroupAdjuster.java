package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedNavGroupAdjuster(double step) implements CappedNavGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedNavGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
