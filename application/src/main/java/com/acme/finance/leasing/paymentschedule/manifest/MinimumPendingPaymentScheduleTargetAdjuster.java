package com.acme.finance.leasing.paymentschedule.manifest;

public record MinimumPendingPaymentScheduleTargetAdjuster(
        double minimum) implements PendingPaymentScheduleTargetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingPaymentScheduleTarget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
