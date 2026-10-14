package com.acme.finance.regreport.attestation.attestationmetric;

public record MinimumFallbackAttestationThresholdAdjuster(double minimum) implements FallbackAttestationThresholdStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackAttestationThreshold item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
