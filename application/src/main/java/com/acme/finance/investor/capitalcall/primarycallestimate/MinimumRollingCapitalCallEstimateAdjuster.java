package com.acme.finance.investor.capitalcall.primarycallestimate;

public record MinimumRollingCapitalCallEstimateAdjuster(double minimum) implements RollingCapitalCallEstimateStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingCapitalCallEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
