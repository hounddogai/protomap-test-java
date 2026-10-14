package com.acme.finance.spendctl.spendlimit.limitpreference;

public record SpendLimitScoreCeilingOffsetAdjuster(double weight) implements SpendLimitScoreAdjuster {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(SpendLimitScore item, double value) {
        return value + item.getCeiling() * weight;
    }
}
