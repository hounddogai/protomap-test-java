package com.acme.finance.fpna.variance.baseline;

public record MinimumManualVarianceBudgetAdjuster(double minimum) implements ManualVarianceBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualVarianceBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
