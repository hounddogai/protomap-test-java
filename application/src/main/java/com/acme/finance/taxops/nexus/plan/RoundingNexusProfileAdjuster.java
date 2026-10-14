package com.acme.finance.taxops.nexus.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusProfileAdjuster(double step) implements NexusProfileAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusProfile item, double value) {
        return Numbers.roundTo(value, step);
    }
}
