package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusRollupAdjuster(double step) implements NexusRollupStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
