package com.acme.finance.regreport.attestation.threshold;

public record CapAttestationBundleAdjuster(double cap) implements AttestationBundleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationBundle item, double value) {
        return Math.min(value, cap);
    }
}
