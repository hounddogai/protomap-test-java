package com.acme.finance.regreport.attestation.attestationthreshold;

public record AttestationVarianceAttemptsOffsetAdjuster(double weight) implements AttestationVarianceModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(AttestationVariance item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
