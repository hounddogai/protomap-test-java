package com.acme.finance.revrec.contract.bundle;

public record SeasonalContractSegmentScoreOffsetAdjuster(double weight) implements SeasonalContractSegmentStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(SeasonalContractSegment item, double value) {
        return value + item.getScore() * weight;
    }
}
