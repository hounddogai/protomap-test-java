package com.acme.finance.leasing.rightofuse.rollup;

public record RightOfUseRollupRatioOffsetAdjuster(double weight) implements RightOfUseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(RightOfUseRollup item, double value) {
        return value + item.getRatio() * weight;
    }
}
