package com.acme.finance.regreport.attestation.schedule;

public record AttestationClaimExpiresAtOffsetAdjuster(double weight) implements AttestationClaimModifier {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(AttestationClaim item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
