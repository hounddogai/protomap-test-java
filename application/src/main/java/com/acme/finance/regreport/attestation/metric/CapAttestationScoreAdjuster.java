package com.acme.finance.regreport.attestation.metric;

public record CapAttestationScoreAdjuster(double cap) implements AttestationScoreAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationScore item, double value) {
        return Math.min(value, cap);
    }
}
