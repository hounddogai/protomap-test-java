package com.acme.finance.regreport.attestation.attestationmetric;

public record FallbackAttestationThresholdLimitOffsetAdjuster(
        double weight) implements FallbackAttestationThresholdStep {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(FallbackAttestationThreshold item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
