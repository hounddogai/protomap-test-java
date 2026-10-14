package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusSegmentAdjuster(double step) implements NexusSegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
