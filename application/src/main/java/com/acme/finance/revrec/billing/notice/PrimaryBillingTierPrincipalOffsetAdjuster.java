package com.acme.finance.revrec.billing.notice;

public record PrimaryBillingTierPrincipalOffsetAdjuster(double weight) implements PrimaryBillingTierStep {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(PrimaryBillingTier item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
