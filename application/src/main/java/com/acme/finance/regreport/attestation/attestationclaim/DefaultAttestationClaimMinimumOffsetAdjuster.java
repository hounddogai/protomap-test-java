package com.acme.finance.regreport.attestation.attestationclaim;

public record DefaultAttestationClaimMinimumOffsetAdjuster(double weight) implements DefaultAttestationClaimFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(DefaultAttestationClaim item, double value) {
        return value + item.getMinimum() * weight;
    }
}
