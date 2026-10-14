package com.acme.finance.revrec.billing.window;

public record BillingWindowInterestRateOffsetAdjuster(double weight) implements BillingWindowStep {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(BillingWindow item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
