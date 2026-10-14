package com.acme.finance.closeops.accrual.notice;

public record AccrualAdjustmentRateOffsetAdjuster(double weight) implements AccrualAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(AccrualAdjustment item, double value) {
        return value + item.getRate() * weight;
    }
}
