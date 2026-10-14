package com.acme.finance.regreport.attestation.attestationmetric;

public record MinimumAttestationDraftAdjuster(double minimum) implements AttestationDraftStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
