package com.acme.finance.leasing.paymentschedule.scheduleslot;

public record MinimumPaymentSchedulePlanAdjuster(double minimum) implements PaymentSchedulePlanStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentSchedulePlan item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
