package com.acme.finance.closeops.periodclose.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodCloseClaimAdjuster(double step) implements PeriodCloseClaimModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodCloseClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
