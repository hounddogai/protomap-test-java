package com.acme.finance.taxops.nexus.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusMappingAdjuster(double step) implements NexusMappingStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
