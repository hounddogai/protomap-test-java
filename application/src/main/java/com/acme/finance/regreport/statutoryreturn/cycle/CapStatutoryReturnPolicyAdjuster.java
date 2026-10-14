package com.acme.finance.regreport.statutoryreturn.cycle;

public record CapStatutoryReturnPolicyAdjuster(double cap) implements StatutoryReturnPolicyFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnPolicy item, double value) {
        return Math.min(value, cap);
    }
}
