package com.acme.finance.investor.capitalcall.primarycallestimate;

public record MinimumFallbackCapitalCallAssignmentAdjuster(
        double minimum) implements FallbackCapitalCallAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackCapitalCallAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
