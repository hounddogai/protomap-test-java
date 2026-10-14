package com.acme.finance.regreport.statutoryreturn.threshold;

public record CapCappedStatutoryReturnVarianceAdjuster(double cap) implements CappedStatutoryReturnVarianceStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedStatutoryReturnVariance item, double value) {
        return Math.min(value, cap);
    }
}
