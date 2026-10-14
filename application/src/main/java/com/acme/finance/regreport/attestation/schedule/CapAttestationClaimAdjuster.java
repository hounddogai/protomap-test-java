package com.acme.finance.regreport.attestation.schedule;

public record CapAttestationClaimAdjuster(double cap) implements AttestationClaimModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationClaim item, double value) {
        return Math.min(value, cap);
    }
}
