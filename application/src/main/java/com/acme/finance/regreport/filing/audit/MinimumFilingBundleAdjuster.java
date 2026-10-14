package com.acme.finance.regreport.filing.audit;

public record MinimumFilingBundleAdjuster(double minimum) implements FilingBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
