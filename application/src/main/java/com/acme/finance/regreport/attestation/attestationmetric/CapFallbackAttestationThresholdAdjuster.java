package com.acme.finance.regreport.attestation.attestationmetric;

public record CapFallbackAttestationThresholdAdjuster(double cap) implements FallbackAttestationThresholdStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackAttestationThreshold item, double value) {
        return Math.min(value, cap);
    }
}
