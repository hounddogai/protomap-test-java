package com.acme.finance.regreport.validation.budget;

public record PercentStrictValidationBudgetAdjuster(double percent) implements StrictValidationBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StrictValidationBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
