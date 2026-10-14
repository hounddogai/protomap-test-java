package com.acme.finance.spendctl.purchasecard.preference;

public record DefaultPurchaseCardScheduleInterestRateOffsetAdjuster(
        double weight) implements DefaultPurchaseCardScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(DefaultPurchaseCardSchedule item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
