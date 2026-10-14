package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavAdjustmentAdjuster(double step) implements NavAdjustmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
