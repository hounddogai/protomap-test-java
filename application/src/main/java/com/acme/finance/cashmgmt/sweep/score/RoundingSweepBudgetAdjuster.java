package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSweepBudgetAdjuster(double step) implements SweepBudgetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SweepBudget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
