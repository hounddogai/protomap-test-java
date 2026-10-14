package com.acme.finance.leasing.rightofuse.metric;

public record RightOfUseBundlePriorityOffsetAdjuster(double weight) implements RightOfUseBundleAdjuster {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(RightOfUseBundle item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
