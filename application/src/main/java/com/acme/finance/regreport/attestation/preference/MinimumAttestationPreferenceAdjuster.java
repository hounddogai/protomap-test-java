package com.acme.finance.regreport.attestation.preference;

public record MinimumAttestationPreferenceAdjuster(double minimum) implements AttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
