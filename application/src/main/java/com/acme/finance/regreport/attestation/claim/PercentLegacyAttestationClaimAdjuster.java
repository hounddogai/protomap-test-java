package com.acme.finance.regreport.attestation.claim;

public record PercentLegacyAttestationClaimAdjuster(double percent) implements LegacyAttestationClaimModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyAttestationClaim item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
