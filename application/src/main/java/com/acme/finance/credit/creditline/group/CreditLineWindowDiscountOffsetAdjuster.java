package com.acme.finance.credit.creditline.group;

public record CreditLineWindowDiscountOffsetAdjuster(double weight) implements CreditLineWindowStep {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(CreditLineWindow item, double value) {
        return value + item.getDiscount() * weight;
    }
}
