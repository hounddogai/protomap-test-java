package com.acme.finance.leasing.paymentschedule.draft;

public record PercentRollingPaymentScheduleOverrideAdjuster(
        double percent) implements RollingPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingPaymentScheduleOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
