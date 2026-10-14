package com.acme.finance.regreport.attestation.threshold;

import java.util.List;

public record TieredBatchedAttestationTargetAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedAttestationTargetFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedAttestationTarget item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
