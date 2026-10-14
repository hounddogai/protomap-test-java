package com.acme.finance.regreport.statutoryreturn.threshold;

public record CapStatutoryReturnThresholdAdjuster(double cap) implements StatutoryReturnThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnThreshold item, double value) {
        return Math.min(value, cap);
    }
}
