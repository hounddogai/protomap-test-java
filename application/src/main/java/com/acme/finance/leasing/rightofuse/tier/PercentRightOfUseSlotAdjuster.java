package com.acme.finance.leasing.rightofuse.tier;

public record PercentRightOfUseSlotAdjuster(double percent) implements RightOfUseSlotFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
