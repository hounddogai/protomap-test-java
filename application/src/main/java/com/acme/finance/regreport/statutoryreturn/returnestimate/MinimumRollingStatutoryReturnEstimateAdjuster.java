package com.acme.finance.regreport.statutoryreturn.returnestimate;

public record MinimumRollingStatutoryReturnEstimateAdjuster(
        double minimum) implements RollingStatutoryReturnEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingStatutoryReturnEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
