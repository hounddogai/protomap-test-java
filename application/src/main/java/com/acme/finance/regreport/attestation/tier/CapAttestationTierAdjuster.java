package com.acme.finance.regreport.attestation.tier;

public record CapAttestationTierAdjuster(double cap) implements AttestationTierAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationTier item, double value) {
        return Math.min(value, cap);
    }
}
