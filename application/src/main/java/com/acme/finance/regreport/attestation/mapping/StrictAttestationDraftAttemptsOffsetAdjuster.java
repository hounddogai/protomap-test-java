package com.acme.finance.regreport.attestation.mapping;

public record StrictAttestationDraftAttemptsOffsetAdjuster(double weight) implements StrictAttestationDraftModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(StrictAttestationDraft item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
