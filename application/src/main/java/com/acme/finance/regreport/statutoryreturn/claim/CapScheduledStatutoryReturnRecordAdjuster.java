package com.acme.finance.regreport.statutoryreturn.claim;

public record CapScheduledStatutoryReturnRecordAdjuster(double cap) implements ScheduledStatutoryReturnRecordStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledStatutoryReturnRecord item, double value) {
        return Math.min(value, cap);
    }
}
