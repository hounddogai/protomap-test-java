package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedNavProfileAdjuster(double step) implements CappedNavProfileModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedNavProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
