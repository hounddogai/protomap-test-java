package com.acme.finance.leasing.paymentschedule.agreement;

public record MinimumDefaultPaymentScheduleBudgetAdjuster(
        double minimum) implements DefaultPaymentScheduleBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultPaymentScheduleBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
