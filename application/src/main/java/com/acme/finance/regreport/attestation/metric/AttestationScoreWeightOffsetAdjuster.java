package com.acme.finance.regreport.attestation.metric;

public record AttestationScoreWeightOffsetAdjuster(double weight) implements AttestationScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus weight times %s", weight);
    }

    @Override
    public double adjust(AttestationScore item, double value) {
        return value + item.getWeight() * weight;
    }
}
