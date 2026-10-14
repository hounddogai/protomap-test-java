package com.acme.finance.regreport.statutoryreturn.returnestimate;

public record CapRollingStatutoryReturnEstimateAdjuster(double cap) implements RollingStatutoryReturnEstimateAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingStatutoryReturnEstimate item, double value) {
        return Math.min(value, cap);
    }
}
