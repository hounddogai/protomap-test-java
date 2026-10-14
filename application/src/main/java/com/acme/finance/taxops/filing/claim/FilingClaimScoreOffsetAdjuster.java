package com.acme.finance.taxops.filing.claim;

public record FilingClaimScoreOffsetAdjuster(double weight) implements FilingClaimAdjuster {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(FilingClaim item, double value) {
        return value + item.getScore() * weight;
    }
}
