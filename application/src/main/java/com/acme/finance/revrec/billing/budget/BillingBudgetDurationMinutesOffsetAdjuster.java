package com.acme.finance.revrec.billing.budget;

public record BillingBudgetDurationMinutesOffsetAdjuster(double weight) implements BillingBudgetStep {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(BillingBudget item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
