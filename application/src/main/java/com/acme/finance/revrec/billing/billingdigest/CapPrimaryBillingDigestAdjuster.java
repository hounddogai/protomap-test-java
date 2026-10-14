package com.acme.finance.revrec.billing.billingdigest;

public record CapPrimaryBillingDigestAdjuster(double cap) implements PrimaryBillingDigestStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryBillingDigest item, double value) {
        return Math.min(value, cap);
    }
}
