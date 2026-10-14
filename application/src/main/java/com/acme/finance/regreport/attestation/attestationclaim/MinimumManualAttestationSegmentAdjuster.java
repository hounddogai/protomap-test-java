package com.acme.finance.regreport.attestation.attestationclaim;

public record MinimumManualAttestationSegmentAdjuster(double minimum) implements ManualAttestationSegmentStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualAttestationSegment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
