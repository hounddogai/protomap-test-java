package com.acme.finance.leasing.paymentschedule.request;

public record MinimumPaymentScheduleBudgetAdjuster(double minimum) implements PaymentScheduleBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PaymentScheduleBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
