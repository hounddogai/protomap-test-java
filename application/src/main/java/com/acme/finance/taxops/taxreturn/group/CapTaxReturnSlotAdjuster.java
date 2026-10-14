package com.acme.finance.taxops.taxreturn.group;

public record CapTaxReturnSlotAdjuster(double cap) implements TaxReturnSlotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnSlot item, double value) {
        return Math.min(value, cap);
    }
}
