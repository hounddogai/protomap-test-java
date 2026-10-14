package com.acme.finance.regreport.attestation.ledger;

public record MinimumLegacyAttestationPreferenceAdjuster(
        double minimum) implements LegacyAttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyAttestationPreference item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
