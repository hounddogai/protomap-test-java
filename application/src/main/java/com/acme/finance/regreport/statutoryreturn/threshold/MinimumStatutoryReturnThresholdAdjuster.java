package com.acme.finance.regreport.statutoryreturn.threshold;

public record MinimumStatutoryReturnThresholdAdjuster(double minimum) implements StatutoryReturnThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StatutoryReturnThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
