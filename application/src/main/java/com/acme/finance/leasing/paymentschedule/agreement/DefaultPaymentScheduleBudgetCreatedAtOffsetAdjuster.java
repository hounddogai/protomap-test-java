package com.acme.finance.leasing.paymentschedule.agreement;

public record DefaultPaymentScheduleBudgetCreatedAtOffsetAdjuster(
        double weight) implements DefaultPaymentScheduleBudgetModifier {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(DefaultPaymentScheduleBudget item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
