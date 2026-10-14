package com.acme.finance.closeops.periodclose.budget;

public record PercentPeriodCloseBudgetAdjuster(double percent) implements PeriodCloseBudgetModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
