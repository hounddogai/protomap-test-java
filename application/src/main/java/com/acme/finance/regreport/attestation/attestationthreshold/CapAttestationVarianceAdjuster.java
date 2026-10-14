package com.acme.finance.regreport.attestation.attestationthreshold;

public record CapAttestationVarianceAdjuster(double cap) implements AttestationVarianceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationVariance item, double value) {
        return Math.min(value, cap);
    }
}
