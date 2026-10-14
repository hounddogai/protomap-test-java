package com.acme.finance.regreport.attestation.claim;

public record LegacyAttestationClaimWindowDaysOffsetAdjuster(double weight) implements LegacyAttestationClaimModifier {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(LegacyAttestationClaim item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
