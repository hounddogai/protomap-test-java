package com.acme.finance.revrec.billing.cycle;

public record CapBillingEstimateAdjuster(double cap) implements BillingEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingEstimate item, double value) {
        return Math.min(value, cap);
    }
}
