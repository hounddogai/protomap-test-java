package com.acme.finance.leasing.rightofuse.plan;

public record CappedRightOfUsePlanQuantityOffsetAdjuster(double weight) implements CappedRightOfUsePlanFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(CappedRightOfUsePlan item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
