package com.acme.finance.spendctl.spendlimit.target;

public record SpendLimitTargetLimitOffsetAdjuster(double weight) implements SpendLimitTargetModifier {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(SpendLimitTarget item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
