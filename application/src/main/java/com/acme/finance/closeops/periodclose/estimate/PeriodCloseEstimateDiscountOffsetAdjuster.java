package com.acme.finance.closeops.periodclose.estimate;

public record PeriodCloseEstimateDiscountOffsetAdjuster(double weight) implements PeriodCloseEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseEstimate item, double value) {
        return value + item.getDiscount() * weight;
    }
}
