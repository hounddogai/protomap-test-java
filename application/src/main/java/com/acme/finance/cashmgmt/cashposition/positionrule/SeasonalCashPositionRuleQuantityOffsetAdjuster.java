package com.acme.finance.cashmgmt.cashposition.positionrule;

public record SeasonalCashPositionRuleQuantityOffsetAdjuster(double weight) implements SeasonalCashPositionRuleFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(SeasonalCashPositionRule item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
