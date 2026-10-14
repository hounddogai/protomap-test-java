package com.acme.finance.revrec.billing.metric;

public record CapRegionalBillingBudgetAdjuster(double cap) implements RegionalBillingBudgetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalBillingBudget item, double value) {
        return Math.min(value, cap);
    }
}
