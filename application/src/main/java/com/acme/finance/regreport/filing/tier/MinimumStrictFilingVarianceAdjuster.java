package com.acme.finance.regreport.filing.tier;

public record MinimumStrictFilingVarianceAdjuster(double minimum) implements StrictFilingVarianceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictFilingVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
