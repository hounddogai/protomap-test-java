package com.acme.finance.regreport.statutoryreturn.cycle;

public record CapManualStatutoryReturnEstimateAdjuster(double cap) implements ManualStatutoryReturnEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualStatutoryReturnEstimate item, double value) {
        return Math.min(value, cap);
    }
}
