package com.acme.finance.leasing.rightofuse.snapshot;

public record RightOfUsePlanVersionOffsetAdjuster(double weight) implements RightOfUsePlanModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(RightOfUsePlan item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
