package com.acme.finance.regreport.attestation.cycle;

import java.util.List;

public record TieredAttestationSnapshotAdjuster(
        List<Double> bounds,
        List<Double> rates) implements AttestationSnapshotModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(AttestationSnapshot item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
