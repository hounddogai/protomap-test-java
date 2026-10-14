package com.acme.finance.taxops.nexus.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusRequestAdjuster(double step) implements NexusRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
