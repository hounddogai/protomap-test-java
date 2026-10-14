package com.acme.finance.closeops.consolidation.quota;

public record SeasonalConsolidationRollupRatioOffsetAdjuster(
        double weight) implements SeasonalConsolidationRollupFactor {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(SeasonalConsolidationRollup item, double value) {
        return value + item.getRatio() * weight;
    }
}
