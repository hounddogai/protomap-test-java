package com.acme.finance.fpna.variance.group;

public record VarianceGroupDiscountOffsetAdjuster(double weight) implements VarianceGroupAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(VarianceGroup item, double value) {
        return value + item.getDiscount() * weight;
    }
}
