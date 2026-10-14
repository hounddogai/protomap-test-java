package com.acme.finance.spendctl.spendlimit.milestone;

public record GlobalSpendLimitRecordBudgetOffsetAdjuster(double weight) implements GlobalSpendLimitRecordStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(GlobalSpendLimitRecord item, double value) {
        return value + item.getBudget() * weight;
    }
}
