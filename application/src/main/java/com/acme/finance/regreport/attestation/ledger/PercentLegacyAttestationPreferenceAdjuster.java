package com.acme.finance.regreport.attestation.ledger;

public record PercentLegacyAttestationPreferenceAdjuster(
        double percent) implements LegacyAttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyAttestationPreference item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
