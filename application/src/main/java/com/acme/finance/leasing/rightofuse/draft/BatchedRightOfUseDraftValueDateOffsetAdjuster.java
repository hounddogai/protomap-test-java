package com.acme.finance.leasing.rightofuse.draft;

public record BatchedRightOfUseDraftValueDateOffsetAdjuster(double weight) implements BatchedRightOfUseDraftAdjuster {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(BatchedRightOfUseDraft item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
