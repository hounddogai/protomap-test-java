package com.acme.finance.spendctl.purchasecard.snapshot;

public record MinimumStrictPurchaseCardScheduleAdjuster(double minimum) implements StrictPurchaseCardScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictPurchaseCardSchedule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
