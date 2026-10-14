package com.acme.finance.leasing.rightofuse.userollup;

public record ManualRightOfUseRollupFxRateOffsetAdjuster(double weight) implements ManualRightOfUseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(ManualRightOfUseRollup item, double value) {
        return value + item.getFxRate() * weight;
    }
}
