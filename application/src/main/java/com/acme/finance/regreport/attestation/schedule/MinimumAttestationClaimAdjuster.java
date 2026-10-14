package com.acme.finance.regreport.attestation.schedule;

public record MinimumAttestationClaimAdjuster(double minimum) implements AttestationClaimModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationClaim item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
