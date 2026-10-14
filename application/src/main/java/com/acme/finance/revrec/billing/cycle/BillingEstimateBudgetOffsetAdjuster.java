package com.acme.finance.revrec.billing.cycle;

public record BillingEstimateBudgetOffsetAdjuster(double weight) implements BillingEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(BillingEstimate item, double value) {
        return value + item.getBudget() * weight;
    }
}
