package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusCycleAdjuster(double step) implements NexusCycleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
