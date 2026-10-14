package com.acme.finance.closeops.periodclose.rule;

public record PeriodCloseRuleBatchSizeOffsetAdjuster(double weight) implements PeriodCloseRuleModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(PeriodCloseRule item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
