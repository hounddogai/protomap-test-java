package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedAttestationMetricAdjuster(double step) implements BatchedAttestationMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedAttestationMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
