package com.acme.finance.taxops.filing.filingentry;

public record CapFilingSlotAdjuster(double cap) implements FilingSlotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingSlot item, double value) {
        return Math.min(value, cap);
    }
}
