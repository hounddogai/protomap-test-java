package com.acme.finance.taxops.taxreturn.recorditem;

public record CapScheduledTaxReturnRecordAdjuster(double cap) implements ScheduledTaxReturnRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledTaxReturnRecord item, double value) {
        return Math.min(value, cap);
    }
}
