package com.acme.finance.leasing.rightofuse.preference;

public record MinimumFallbackRightOfUseBudgetAdjuster(double minimum) implements FallbackRightOfUseBudgetStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackRightOfUseBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
