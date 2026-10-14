package com.acme.finance.leasing.rightofuse.preference;

public record PercentFallbackRightOfUseBudgetAdjuster(double percent) implements FallbackRightOfUseBudgetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackRightOfUseBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
