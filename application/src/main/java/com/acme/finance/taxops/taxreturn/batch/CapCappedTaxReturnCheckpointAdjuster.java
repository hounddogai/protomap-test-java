package com.acme.finance.taxops.taxreturn.batch;

public record CapCappedTaxReturnCheckpointAdjuster(double cap) implements CappedTaxReturnCheckpointFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedTaxReturnCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
