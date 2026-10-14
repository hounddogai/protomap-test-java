package com.acme.finance.leasing.rightofuse.assignment;

public record RightOfUseMetricMinimumOffsetAdjuster(double weight) implements RightOfUseMetricAdjuster {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(RightOfUseMetric item, double value) {
        return value + item.getMinimum() * weight;
    }
}
