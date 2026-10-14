package com.acme.finance.regreport.attestation.claim;

public record MinimumAttestationSegmentAdjuster(double minimum) implements AttestationSegmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AttestationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
