package com.acme.finance.investor.commitment.audit;

public record WeightedCommitmentBaselineFloorValueOffsetAdjuster(
        double weight) implements WeightedCommitmentBaselineStep {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(WeightedCommitmentBaseline item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
