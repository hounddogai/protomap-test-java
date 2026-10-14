package com.acme.finance.regreport.attestation.slot;

public record AttestationProfileCeilingOffsetAdjuster(double weight) implements AttestationProfileModifier {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(AttestationProfile item, double value) {
        return value + item.getCeiling() * weight;
    }
}
