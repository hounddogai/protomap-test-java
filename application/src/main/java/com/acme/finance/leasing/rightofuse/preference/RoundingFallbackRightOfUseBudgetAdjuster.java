package com.acme.finance.leasing.rightofuse.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackRightOfUseBudgetAdjuster(double step) implements FallbackRightOfUseBudgetStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackRightOfUseBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
