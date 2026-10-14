package com.acme.finance.cashmgmt.cashposition.draft;

public record MinimumLenientCashPositionPlanAdjuster(double minimum) implements LenientCashPositionPlanFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LenientCashPositionPlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
