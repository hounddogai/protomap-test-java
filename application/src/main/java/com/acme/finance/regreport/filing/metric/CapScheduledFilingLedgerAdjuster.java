package com.acme.finance.regreport.filing.metric;

public record CapScheduledFilingLedgerAdjuster(double cap) implements ScheduledFilingLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledFilingLedger item, double value) {
        return Math.min(value, cap);
    }
}
