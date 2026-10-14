package com.acme.finance.credit.creditline.budget;

public record CapDefaultCreditLineBudgetAdjuster(double cap) implements DefaultCreditLineBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultCreditLineBudget item, double value) {
        return Math.min(value, cap);
    }
}
