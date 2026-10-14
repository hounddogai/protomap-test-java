package com.acme.finance.spendctl.purchasecard.snapshot;

public record CapStrictPurchaseCardScheduleAdjuster(double cap) implements StrictPurchaseCardScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictPurchaseCardSchedule item, double value) {
        return Math.min(value, cap);
    }
}
