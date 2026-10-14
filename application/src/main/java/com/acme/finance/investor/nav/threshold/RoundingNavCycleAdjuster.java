package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavCycleAdjuster(double step) implements NavCycleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
