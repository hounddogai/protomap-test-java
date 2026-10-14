package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodCloseBudgetAdjuster(double step) implements PeriodCloseBudgetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodCloseBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
