package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record MinimumPaymentScheduleExceptionAdjuster(double minimum) implements PaymentScheduleExceptionStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleException item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
