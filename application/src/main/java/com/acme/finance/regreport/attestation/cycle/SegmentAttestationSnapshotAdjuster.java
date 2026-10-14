package com.acme.finance.regreport.attestation.cycle;

import java.util.Map;

public record SegmentAttestationSnapshotAdjuster(Map<String, Double> factors) implements AttestationSnapshotModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(AttestationSnapshot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
