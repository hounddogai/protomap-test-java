package com.acme.finance.revrec.billing.budget;

public record PercentBillingBudgetAdjuster(double percent) implements BillingBudgetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
