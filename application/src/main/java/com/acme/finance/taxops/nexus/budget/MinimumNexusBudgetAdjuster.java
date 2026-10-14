package com.acme.finance.taxops.nexus.budget;

public record MinimumNexusBudgetAdjuster(double minimum) implements NexusBudgetFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusBudget item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
