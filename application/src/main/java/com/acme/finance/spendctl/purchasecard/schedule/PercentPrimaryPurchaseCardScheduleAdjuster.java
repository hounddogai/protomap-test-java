package com.acme.finance.spendctl.purchasecard.schedule;

public record PercentPrimaryPurchaseCardScheduleAdjuster(double percent) implements PrimaryPurchaseCardScheduleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryPurchaseCardSchedule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
