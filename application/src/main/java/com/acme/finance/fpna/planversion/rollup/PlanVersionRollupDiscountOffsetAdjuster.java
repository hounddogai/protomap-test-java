package com.acme.finance.fpna.planversion.rollup;

public record PlanVersionRollupDiscountOffsetAdjuster(double weight) implements PlanVersionRollupFactor {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(PlanVersionRollup item, double value) {
        return value + item.getDiscount() * weight;
    }
}
