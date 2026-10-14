package com.acme.finance.regreport.attestation.tier;

public record MinimumAttestationRequestAdjuster(double minimum) implements AttestationRequestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationRequest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
