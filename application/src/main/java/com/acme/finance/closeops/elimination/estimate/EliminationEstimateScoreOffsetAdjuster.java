package com.acme.finance.closeops.elimination.estimate;

public record EliminationEstimateScoreOffsetAdjuster(double weight) implements EliminationEstimateStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(EliminationEstimate item, double value) {
        return value + item.getScore() * weight;
    }
}
