package com.acme.finance.regreport.attestation.attestationthreshold;

public record PercentCappedAttestationThresholdAdjuster(double percent) implements CappedAttestationThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedAttestationThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
