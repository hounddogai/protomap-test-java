package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusVarianceAdjuster(double step) implements NexusVarianceModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusVariance item, double value) {
        return Numbers.roundTo(value, step);
    }
}
