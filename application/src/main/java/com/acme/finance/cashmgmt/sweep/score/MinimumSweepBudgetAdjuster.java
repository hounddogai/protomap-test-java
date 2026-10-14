package com.acme.finance.cashmgmt.sweep.score;

public record MinimumSweepBudgetAdjuster(double minimum) implements SweepBudgetModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(SweepBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
