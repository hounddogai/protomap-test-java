package com.acme.finance.taxops.nexus.baseline;

public record PercentNexusSegmentAdjuster(double percent) implements NexusSegmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NexusSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
