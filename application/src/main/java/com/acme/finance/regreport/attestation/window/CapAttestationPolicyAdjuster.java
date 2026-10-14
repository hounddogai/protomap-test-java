package com.acme.finance.regreport.attestation.window;

public record CapAttestationPolicyAdjuster(double cap) implements AttestationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
