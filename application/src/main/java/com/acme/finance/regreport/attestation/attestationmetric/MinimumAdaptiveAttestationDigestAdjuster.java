package com.acme.finance.regreport.attestation.attestationmetric;

public record MinimumAdaptiveAttestationDigestAdjuster(double minimum) implements AdaptiveAttestationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveAttestationDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
