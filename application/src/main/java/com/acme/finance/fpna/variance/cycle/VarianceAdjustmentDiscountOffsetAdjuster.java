package com.acme.finance.fpna.variance.cycle;

public record VarianceAdjustmentDiscountOffsetAdjuster(double weight) implements VarianceAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(VarianceAdjustment item, double value) {
        return value + item.getDiscount() * weight;
    }
}
