package com.acme.finance.regreport.attestation.target;

public record AttestationEntryAttemptsOffsetAdjuster(double weight) implements AttestationEntryStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(AttestationEntry item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
