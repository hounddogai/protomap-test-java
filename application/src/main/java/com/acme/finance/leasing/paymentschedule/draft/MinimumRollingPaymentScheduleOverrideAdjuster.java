package com.acme.finance.leasing.paymentschedule.draft;

public record MinimumRollingPaymentScheduleOverrideAdjuster(
        double minimum) implements RollingPaymentScheduleOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RollingPaymentScheduleOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
