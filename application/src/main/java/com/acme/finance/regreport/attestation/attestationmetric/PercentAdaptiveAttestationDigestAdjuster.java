package com.acme.finance.regreport.attestation.attestationmetric;

public record PercentAdaptiveAttestationDigestAdjuster(double percent) implements AdaptiveAttestationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptiveAttestationDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
