package com.acme.finance.regreport.attestation.attestationmetric;

public record CapBatchedAttestationMetricAdjuster(double cap) implements BatchedAttestationMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedAttestationMetric item, double value) {
        return Math.min(value, cap);
    }
}
