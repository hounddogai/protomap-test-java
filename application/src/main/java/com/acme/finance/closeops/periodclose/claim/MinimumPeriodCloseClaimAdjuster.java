package com.acme.finance.closeops.periodclose.claim;

public record MinimumPeriodCloseClaimAdjuster(double minimum) implements PeriodCloseClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PeriodCloseClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
