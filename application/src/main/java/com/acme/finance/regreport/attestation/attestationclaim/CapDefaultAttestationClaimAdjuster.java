package com.acme.finance.regreport.attestation.attestationclaim;

public record CapDefaultAttestationClaimAdjuster(double cap) implements DefaultAttestationClaimFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultAttestationClaim item, double value) {
        return Math.min(value, cap);
    }
}
