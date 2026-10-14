package com.acme.finance.credit.covenant.notice;

public record MinimumCovenantBatchAdjuster(double minimum) implements CovenantBatchFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CovenantBatch item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
