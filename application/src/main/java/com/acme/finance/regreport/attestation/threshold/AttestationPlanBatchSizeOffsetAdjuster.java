package com.acme.finance.regreport.attestation.threshold;

public record AttestationPlanBatchSizeOffsetAdjuster(double weight) implements AttestationPlanAdjuster {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(AttestationPlan item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
