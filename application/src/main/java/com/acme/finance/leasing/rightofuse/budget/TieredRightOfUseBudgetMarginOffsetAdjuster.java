package com.acme.finance.leasing.rightofuse.budget;

public record TieredRightOfUseBudgetMarginOffsetAdjuster(double weight) implements TieredRightOfUseBudgetFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(TieredRightOfUseBudget item, double value) {
        return value + item.getMargin() * weight;
    }
}
