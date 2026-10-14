package com.acme.finance.regreport.attestation.attestationmetric;

public record CapAttestationDraftAdjuster(double cap) implements AttestationDraftStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationDraft item, double value) {
        return Math.min(value, cap);
    }
}
