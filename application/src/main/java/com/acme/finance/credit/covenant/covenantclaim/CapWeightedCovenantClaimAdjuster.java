package com.acme.finance.credit.covenant.covenantclaim;

public record CapWeightedCovenantClaimAdjuster(double cap) implements WeightedCovenantClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WeightedCovenantClaim item, double value) {
        return Math.min(value, cap);
    }
}
