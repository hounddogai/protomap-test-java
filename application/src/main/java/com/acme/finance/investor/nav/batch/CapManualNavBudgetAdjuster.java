package com.acme.finance.investor.nav.batch;

public record CapManualNavBudgetAdjuster(double cap) implements ManualNavBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ManualNavBudget item, double value) {
        return Math.min(value, cap);
    }
}
