package com.acme.finance.taxops.filing.filingclaim;

public record RollingFilingClaimExpiresAtOffsetAdjuster(double weight) implements RollingFilingClaimModifier {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(RollingFilingClaim item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
