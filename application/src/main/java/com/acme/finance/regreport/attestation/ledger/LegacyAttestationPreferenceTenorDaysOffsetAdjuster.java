package com.acme.finance.regreport.attestation.ledger;

public record LegacyAttestationPreferenceTenorDaysOffsetAdjuster(
        double weight) implements LegacyAttestationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(LegacyAttestationPreference item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
