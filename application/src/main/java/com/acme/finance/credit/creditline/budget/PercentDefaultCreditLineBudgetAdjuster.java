package com.acme.finance.credit.creditline.budget;

public record PercentDefaultCreditLineBudgetAdjuster(double percent) implements DefaultCreditLineBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultCreditLineBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
