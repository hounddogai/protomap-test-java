package com.acme.finance.taxops.nexus.budget;

public record CapNexusBudgetAdjuster(double cap) implements NexusBudgetFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusBudget item, double value) {
        return Math.min(value, cap);
    }
}
