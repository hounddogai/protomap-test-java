package com.acme.finance.regreport.statutoryreturn.entry;

public record CapStatutoryReturnClaimAdjuster(double cap) implements StatutoryReturnClaimFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnClaim item, double value) {
        return Math.min(value, cap);
    }
}
