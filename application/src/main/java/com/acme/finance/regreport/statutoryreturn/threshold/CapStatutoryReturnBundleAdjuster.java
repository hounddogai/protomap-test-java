package com.acme.finance.regreport.statutoryreturn.threshold;

public record CapStatutoryReturnBundleAdjuster(double cap) implements StatutoryReturnBundleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnBundle item, double value) {
        return Math.min(value, cap);
    }
}
