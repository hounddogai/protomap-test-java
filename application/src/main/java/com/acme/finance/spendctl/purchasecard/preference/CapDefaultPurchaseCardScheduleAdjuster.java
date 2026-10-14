package com.acme.finance.spendctl.purchasecard.preference;

public record CapDefaultPurchaseCardScheduleAdjuster(double cap) implements DefaultPurchaseCardScheduleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultPurchaseCardSchedule item, double value) {
        return Math.min(value, cap);
    }
}
