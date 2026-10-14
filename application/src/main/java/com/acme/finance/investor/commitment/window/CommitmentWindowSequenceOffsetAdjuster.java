package com.acme.finance.investor.commitment.window;

public record CommitmentWindowSequenceOffsetAdjuster(double weight) implements CommitmentWindowStep {
    @Override
    public String describe() {
        return String.format("plus sequence times %s", weight);
    }

    @Override
    public double adjust(CommitmentWindow item, double value) {
        return value + (double) item.getSequence() * weight;
    }
}
