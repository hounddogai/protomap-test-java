package com.acme.finance.regreport.statutoryreturn.notice;

public record CapStatutoryReturnEntryAdjuster(double cap) implements StatutoryReturnEntryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StatutoryReturnEntry item, double value) {
        return Math.min(value, cap);
    }
}
