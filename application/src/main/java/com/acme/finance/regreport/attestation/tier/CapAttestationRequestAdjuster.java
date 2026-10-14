package com.acme.finance.regreport.attestation.tier;

public record CapAttestationRequestAdjuster(double cap) implements AttestationRequestAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationRequest item, double value) {
        return Math.min(value, cap);
    }
}
