package com.acme.finance.leasing.lease.rollup;

public record LeaseTargetDiscountOffsetAdjuster(double weight) implements LeaseTargetModifier {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(LeaseTarget item, double value) {
        return value + item.getDiscount() * weight;
    }
}
