package com.acme.finance.closeops.consolidation.rule;

public record ConsolidationScoreBatchSizeOffsetAdjuster(double weight) implements ConsolidationScoreModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(ConsolidationScore item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
