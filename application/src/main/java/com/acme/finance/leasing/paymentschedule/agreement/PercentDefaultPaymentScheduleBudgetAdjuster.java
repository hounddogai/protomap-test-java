package com.acme.finance.leasing.paymentschedule.agreement;

public record PercentDefaultPaymentScheduleBudgetAdjuster(
        double percent) implements DefaultPaymentScheduleBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultPaymentScheduleBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
