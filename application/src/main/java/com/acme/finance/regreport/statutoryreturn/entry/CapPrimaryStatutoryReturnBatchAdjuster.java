package com.acme.finance.regreport.statutoryreturn.entry;

public record CapPrimaryStatutoryReturnBatchAdjuster(double cap) implements PrimaryStatutoryReturnBatchModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryStatutoryReturnBatch item, double value) {
        return Math.min(value, cap);
    }
}
