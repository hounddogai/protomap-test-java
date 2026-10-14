package com.acme.finance.credit.limitbreach.recorditem;

public record MinimumLimitBreachRecordAdjuster(double minimum) implements LimitBreachRecordFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachRecord item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
