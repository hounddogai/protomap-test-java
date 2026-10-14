package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualVarianceBudgetAdjuster(double step) implements ManualVarianceBudgetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualVarianceBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
