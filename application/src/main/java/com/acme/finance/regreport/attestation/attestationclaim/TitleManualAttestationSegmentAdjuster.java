package com.acme.finance.regreport.attestation.attestationclaim;

import java.util.Map;

public record TitleManualAttestationSegmentAdjuster(
        Map<String, Double> factors) implements ManualAttestationSegmentStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ManualAttestationSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
