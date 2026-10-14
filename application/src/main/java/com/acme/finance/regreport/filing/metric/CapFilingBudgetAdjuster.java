package com.acme.finance.regreport.filing.metric;

public record CapFilingBudgetAdjuster(double cap) implements FilingBudgetStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingBudget item, double value) {
        return Math.min(value, cap);
    }
}
