package com.acme.finance.leasing.rightofuse.segment;

public record RightOfUseVarianceCostOffsetAdjuster(double weight) implements RightOfUseVarianceModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(RightOfUseVariance item, double value) {
        return value + item.getCost() * weight;
    }
}
