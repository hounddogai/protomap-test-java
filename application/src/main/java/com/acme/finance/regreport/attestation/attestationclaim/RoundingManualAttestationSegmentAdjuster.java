package com.acme.finance.regreport.attestation.attestationclaim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualAttestationSegmentAdjuster(double step) implements ManualAttestationSegmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualAttestationSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
