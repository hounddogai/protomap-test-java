package com.acme.finance.regreport.attestation.target;

public record CapAttestationEntryAdjuster(double cap) implements AttestationEntryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationEntry item, double value) {
        return Math.min(value, cap);
    }
}
