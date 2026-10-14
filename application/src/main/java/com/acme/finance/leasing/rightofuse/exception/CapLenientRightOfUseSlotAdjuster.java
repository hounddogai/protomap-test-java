package com.acme.finance.leasing.rightofuse.exception;

public record CapLenientRightOfUseSlotAdjuster(double cap) implements LenientRightOfUseSlotAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientRightOfUseSlot item, double value) {
        return Math.min(value, cap);
    }
}
