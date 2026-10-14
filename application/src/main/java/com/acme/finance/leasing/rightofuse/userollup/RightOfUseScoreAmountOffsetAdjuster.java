package com.acme.finance.leasing.rightofuse.userollup;

public record RightOfUseScoreAmountOffsetAdjuster(double weight) implements RightOfUseScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(RightOfUseScore item, double value) {
        return value + item.getAmount() * weight;
    }
}
