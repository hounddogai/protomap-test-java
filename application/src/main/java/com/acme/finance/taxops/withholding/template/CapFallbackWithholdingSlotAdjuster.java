package com.acme.finance.taxops.withholding.template;

public record CapFallbackWithholdingSlotAdjuster(double cap) implements FallbackWithholdingSlotFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackWithholdingSlot item, double value) {
        return Math.min(value, cap);
    }
}
