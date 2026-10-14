package com.acme.finance.regreport.statutoryreturn.digest;

public record MinimumRegionalStatutoryReturnTargetAdjuster(
        double minimum) implements RegionalStatutoryReturnTargetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalStatutoryReturnTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
