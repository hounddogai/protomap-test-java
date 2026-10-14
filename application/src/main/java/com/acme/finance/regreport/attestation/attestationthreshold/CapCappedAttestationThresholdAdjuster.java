package com.acme.finance.regreport.attestation.attestationthreshold;

public record CapCappedAttestationThresholdAdjuster(double cap) implements CappedAttestationThresholdFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedAttestationThreshold item, double value) {
        return Math.min(value, cap);
    }
}
