package com.acme.finance.taxops.withholding.withholdingrule;

public record CapLenientWithholdingSlotAdjuster(double cap) implements LenientWithholdingSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientWithholdingSlot item, double value) {
        return Math.min(value, cap);
    }
}
