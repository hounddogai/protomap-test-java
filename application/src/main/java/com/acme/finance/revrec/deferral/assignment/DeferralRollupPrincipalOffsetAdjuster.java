package com.acme.finance.revrec.deferral.assignment;

public record DeferralRollupPrincipalOffsetAdjuster(double weight) implements DeferralRollupStep {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(DeferralRollup item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
