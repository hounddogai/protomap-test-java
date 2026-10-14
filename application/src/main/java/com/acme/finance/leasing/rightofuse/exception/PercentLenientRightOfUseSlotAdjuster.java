package com.acme.finance.leasing.rightofuse.exception;

public record PercentLenientRightOfUseSlotAdjuster(double percent) implements LenientRightOfUseSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientRightOfUseSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
