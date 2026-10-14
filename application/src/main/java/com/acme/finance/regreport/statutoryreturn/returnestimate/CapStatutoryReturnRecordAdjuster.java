package com.acme.finance.regreport.statutoryreturn.returnestimate;

public record CapStatutoryReturnRecordAdjuster(double cap) implements StatutoryReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnRecord item, double value) {
        return Math.min(value, cap);
    }
}
