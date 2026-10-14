package com.acme.finance.regreport.attestation.claim;

public record CapAttestationSegmentAdjuster(double cap) implements AttestationSegmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AttestationSegment item, double value) {
        return Math.min(value, cap);
    }
}
