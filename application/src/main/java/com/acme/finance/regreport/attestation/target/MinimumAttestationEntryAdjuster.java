package com.acme.finance.regreport.attestation.target;

public record MinimumAttestationEntryAdjuster(double minimum) implements AttestationEntryStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationEntry item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
