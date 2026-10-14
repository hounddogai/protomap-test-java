package com.acme.finance.regreport.attestation.attestationthreshold;

public record CappedAttestationThresholdVersionOffsetAdjuster(
        double weight) implements CappedAttestationThresholdFactor {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(CappedAttestationThreshold item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
