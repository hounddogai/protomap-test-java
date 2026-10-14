package com.acme.finance.revrec.contract.variance;

public record ContractCheckpointExpiresAtOffsetAdjuster(double weight) implements ContractCheckpointModifier {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(ContractCheckpoint item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
