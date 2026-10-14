package com.acme.finance.regreport.statutoryreturn.score;

public record CapPrimaryStatutoryReturnVarianceAdjuster(double cap) implements PrimaryStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryStatutoryReturnVariance item, double value) {
        return Math.min(value, cap);
    }
}
