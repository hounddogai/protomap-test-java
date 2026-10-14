package com.acme.finance.regreport.filing.filingcheckpoint;

public record MinimumFilingBaselineAdjuster(double minimum) implements FilingBaselineModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingBaseline item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
