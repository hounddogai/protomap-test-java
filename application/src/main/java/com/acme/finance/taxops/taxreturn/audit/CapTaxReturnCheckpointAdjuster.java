package com.acme.finance.taxops.taxreturn.audit;

public record CapTaxReturnCheckpointAdjuster(double cap) implements TaxReturnCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
