package com.acme.finance.taxops.withholding.slot;

public record CapWithholdingSlotAdjuster(double cap) implements WithholdingSlotStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingSlot item, double value) {
        return Math.min(value, cap);
    }
}
