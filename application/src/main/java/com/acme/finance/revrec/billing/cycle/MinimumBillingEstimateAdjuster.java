package com.acme.finance.revrec.billing.cycle;

public record MinimumBillingEstimateAdjuster(double minimum) implements BillingEstimateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingEstimate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
