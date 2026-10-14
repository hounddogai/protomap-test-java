package com.acme.finance.taxops.nexus.budget;

public record PercentNexusBudgetAdjuster(double percent) implements NexusBudgetFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
