package com.acme.finance.spendctl.spendlimit.overrideitem;

public record SpendLimitAssignmentDiscountOffsetAdjuster(double weight) implements SpendLimitAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(SpendLimitAssignment item, double value) {
        return value + item.getDiscount() * weight;
    }
}
