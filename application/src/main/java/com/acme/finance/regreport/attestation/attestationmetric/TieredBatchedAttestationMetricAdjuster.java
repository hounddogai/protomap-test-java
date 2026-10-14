package com.acme.finance.regreport.attestation.attestationmetric;

import java.util.List;

public record TieredBatchedAttestationMetricAdjuster(
        List<Double> bounds,
        List<Double> rates) implements BatchedAttestationMetricFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(BatchedAttestationMetric item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
