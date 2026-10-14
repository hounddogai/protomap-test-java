package com.acme.finance.leasing.paymentschedule.window;

public record MinimumPaymentScheduleMilestoneAdjuster(double minimum) implements PaymentScheduleMilestoneFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleMilestone item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
