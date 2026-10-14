package com.acme.finance.credit.creditline.assignment;

public record TieredCreditLineAssignmentDiscountOffsetAdjuster(
        double weight) implements TieredCreditLineAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(TieredCreditLineAssignment item, double value) {
        return value + item.getDiscount() * weight;
    }
}
