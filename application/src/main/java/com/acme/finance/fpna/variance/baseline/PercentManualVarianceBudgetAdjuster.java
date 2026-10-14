package com.acme.finance.fpna.variance.baseline;

public record PercentManualVarianceBudgetAdjuster(double percent) implements ManualVarianceBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualVarianceBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
