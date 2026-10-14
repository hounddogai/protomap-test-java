package com.acme.finance.leasing.paymentschedule.request;

public record PaymentScheduleBudgetInterestRateOffsetAdjuster(double weight) implements PaymentScheduleBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(PaymentScheduleBudget item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
