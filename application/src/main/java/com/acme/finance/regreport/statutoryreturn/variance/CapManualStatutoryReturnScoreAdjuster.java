package com.acme.finance.regreport.statutoryreturn.variance;

public record CapManualStatutoryReturnScoreAdjuster(double cap) implements ManualStatutoryReturnScoreModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualStatutoryReturnScore item, double value) {
        return Math.min(value, cap);
    }
}
