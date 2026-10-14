package com.acme.finance.fpna.variance.recorditem;

public record VariancePolicyAmountOffsetAdjuster(double weight) implements VariancePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(VariancePolicy item, double value) {
        return value + item.getAmount() * weight;
    }
}
