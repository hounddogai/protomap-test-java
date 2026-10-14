package com.acme.finance.regreport.attestation.claim;

public record AttestationSegmentMinimumOffsetAdjuster(double weight) implements AttestationSegmentFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(AttestationSegment item, double value) {
        return value + item.getMinimum() * weight;
    }
}
