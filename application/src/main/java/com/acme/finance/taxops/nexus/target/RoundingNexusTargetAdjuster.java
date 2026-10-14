package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusTargetAdjuster(double step) implements NexusTargetAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
