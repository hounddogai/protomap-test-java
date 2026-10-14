package com.acme.finance.revrec.billing.cycle;

public record PercentBillingEstimateAdjuster(double percent) implements BillingEstimateFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
