package com.acme.finance.credit.creditline.linegroup;

public record CapCreditLineBudgetAdjuster(double cap) implements CreditLineBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineBudget item, double value) {
        return Math.min(value, cap);
    }
}
