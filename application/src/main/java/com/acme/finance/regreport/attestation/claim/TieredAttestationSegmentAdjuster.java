package com.acme.finance.regreport.attestation.claim;

import java.util.List;

public record TieredAttestationSegmentAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AttestationSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AttestationSegment item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
