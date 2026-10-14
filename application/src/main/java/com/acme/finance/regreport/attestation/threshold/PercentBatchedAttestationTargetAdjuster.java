package com.acme.finance.regreport.attestation.threshold;

public record PercentBatchedAttestationTargetAdjuster(double percent) implements BatchedAttestationTargetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BatchedAttestationTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
