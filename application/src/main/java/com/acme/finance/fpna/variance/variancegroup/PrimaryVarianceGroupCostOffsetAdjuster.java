package com.acme.finance.fpna.variance.variancegroup;

public record PrimaryVarianceGroupCostOffsetAdjuster(double weight) implements PrimaryVarianceGroupAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(PrimaryVarianceGroup item, double value) {
        return value + item.getCost() * weight;
    }
}
