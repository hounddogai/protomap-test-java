package com.acme.finance.leasing.rightofuse.preference;

public record FallbackRightOfUseBudgetCeilingOffsetAdjuster(double weight) implements FallbackRightOfUseBudgetStep {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(FallbackRightOfUseBudget item, double value) {
        return value + item.getCeiling() * weight;
    }
}
