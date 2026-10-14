package com.acme.finance.regreport.attestation.claim;

public record CapLegacyAttestationClaimAdjuster(double cap) implements LegacyAttestationClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyAttestationClaim item, double value) {
        return Math.min(value, cap);
    }
}
