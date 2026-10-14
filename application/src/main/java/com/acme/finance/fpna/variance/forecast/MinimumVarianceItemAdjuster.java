package com.acme.finance.fpna.variance.forecast;

public record MinimumVarianceItemAdjuster(double minimum) implements VarianceItemFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(VarianceItem item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
