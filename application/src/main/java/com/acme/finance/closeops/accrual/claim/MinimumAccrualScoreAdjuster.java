package com.acme.finance.closeops.accrual.claim;

public record MinimumAccrualScoreAdjuster(double minimum) implements AccrualScoreFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AccrualScore item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
