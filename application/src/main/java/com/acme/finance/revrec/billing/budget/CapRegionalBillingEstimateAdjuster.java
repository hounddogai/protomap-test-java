package com.acme.finance.revrec.billing.budget;

public record CapRegionalBillingEstimateAdjuster(double cap) implements RegionalBillingEstimateFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalBillingEstimate item, double value) {
        return Math.min(value, cap);
    }
}
