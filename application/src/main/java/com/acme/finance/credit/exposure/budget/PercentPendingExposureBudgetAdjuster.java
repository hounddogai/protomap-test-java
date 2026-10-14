package com.acme.finance.credit.exposure.budget;

public record PercentPendingExposureBudgetAdjuster(double percent) implements PendingExposureBudgetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingExposureBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
