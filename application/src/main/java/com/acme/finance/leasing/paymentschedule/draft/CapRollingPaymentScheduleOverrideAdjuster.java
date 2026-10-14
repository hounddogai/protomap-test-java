package com.acme.finance.leasing.paymentschedule.draft;

public record CapRollingPaymentScheduleOverrideAdjuster(double cap) implements RollingPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RollingPaymentScheduleOverride item, double value) {
        return Math.min(value, cap);
    }
}
