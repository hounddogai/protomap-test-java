package com.acme.finance.regreport.attestation.ledger;

public record CapLegacyAttestationPreferenceAdjuster(double cap) implements LegacyAttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyAttestationPreference item, double value) {
        return Math.min(value, cap);
    }
}
