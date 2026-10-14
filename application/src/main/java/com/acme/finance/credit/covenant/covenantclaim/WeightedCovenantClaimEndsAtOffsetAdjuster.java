package com.acme.finance.credit.covenant.covenantclaim;

public record WeightedCovenantClaimEndsAtOffsetAdjuster(double weight) implements WeightedCovenantClaimModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(WeightedCovenantClaim item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
