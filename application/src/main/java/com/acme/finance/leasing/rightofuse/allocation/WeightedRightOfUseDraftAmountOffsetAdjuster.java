package com.acme.finance.leasing.rightofuse.allocation;

public record WeightedRightOfUseDraftAmountOffsetAdjuster(double weight) implements WeightedRightOfUseDraftFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(WeightedRightOfUseDraft item, double value) {
        return value + item.getAmount() * weight;
    }
}
