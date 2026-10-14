package com.acme.finance.regreport.filing.baseline;

public record MinimumCappedFilingBaselineAdjuster(double minimum) implements CappedFilingBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedFilingBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
