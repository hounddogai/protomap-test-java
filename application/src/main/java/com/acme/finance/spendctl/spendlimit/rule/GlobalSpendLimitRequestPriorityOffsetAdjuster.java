package com.acme.finance.spendctl.spendlimit.rule;

public record GlobalSpendLimitRequestPriorityOffsetAdjuster(double weight) implements GlobalSpendLimitRequestFactor {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(GlobalSpendLimitRequest item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
