package com.acme.finance.leasing.paymentschedule.item;

public record MinimumPaymentScheduleItemAdjuster(double minimum) implements PaymentScheduleItemAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleItem item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
