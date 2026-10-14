package com.acme.finance.regreport.statutoryreturn.threshold;

public record MinimumStatutoryReturnBundleAdjuster(double minimum) implements StatutoryReturnBundleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnBundle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
