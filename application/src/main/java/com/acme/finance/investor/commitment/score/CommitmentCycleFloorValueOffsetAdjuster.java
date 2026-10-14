package com.acme.finance.investor.commitment.score;

public record CommitmentCycleFloorValueOffsetAdjuster(double weight) implements CommitmentCycleModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(CommitmentCycle item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
