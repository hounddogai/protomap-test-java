package com.acme.finance.regreport.statutoryreturn.claim;

public record CapStatutoryReturnCheckpointAdjuster(double cap) implements StatutoryReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
