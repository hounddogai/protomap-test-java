package com.acme.finance.spendctl.spendlimit.overrideitem;

public record SeasonalSpendLimitBatchFloorValueOffsetAdjuster(
        double weight) implements SeasonalSpendLimitBatchModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(SeasonalSpendLimitBatch item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
