package com.acme.finance.leasing.paymentschedule.score;

public record MinimumPaymentScheduleEntryAdjuster(double minimum) implements PaymentScheduleEntryAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
