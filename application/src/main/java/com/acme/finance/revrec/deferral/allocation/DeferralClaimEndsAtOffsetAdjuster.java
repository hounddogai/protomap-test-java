package com.acme.finance.revrec.deferral.allocation;

public record DeferralClaimEndsAtOffsetAdjuster(double weight) implements DeferralClaimStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(DeferralClaim item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
