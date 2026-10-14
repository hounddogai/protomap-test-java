package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPaymentScheduleBudgetAdjuster(double step) implements PaymentScheduleBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PaymentScheduleBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
