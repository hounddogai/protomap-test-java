package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualPeriodCloseTierAdjuster(double step) implements ManualPeriodCloseTierModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualPeriodCloseTier item, double value) {
        return Numbers.roundTo(value, step);
    }
}
