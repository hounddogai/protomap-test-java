package com.acme.finance.spendctl.spendlimit.digest;

public record FallbackSpendLimitDigestBudgetOffsetAdjuster(double weight) implements FallbackSpendLimitDigestStep {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(FallbackSpendLimitDigest item, double value) {
        return value + item.getBudget() * weight;
    }
}
