package com.acme.finance.fpna.variance.metric;

public record VarianceTierMarginOffsetAdjuster(double weight) implements VarianceTierFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(VarianceTier item, double value) {
        return value + item.getMargin() * weight;
    }
}
