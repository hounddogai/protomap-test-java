package com.acme.finance.leasing.rightofuse.exception;

public record LenientRightOfUseSlotVersionOffsetAdjuster(double weight) implements LenientRightOfUseSlotAdjuster {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(LenientRightOfUseSlot item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
