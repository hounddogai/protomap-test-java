package com.acme.finance.revrec.billing.billingdigest;

public record PercentPrimaryBillingDigestAdjuster(double percent) implements PrimaryBillingDigestStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryBillingDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
