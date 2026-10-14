package com.acme.finance.taxops.nexus.checkpoint;

public record CapNexusVarianceAdjuster(double cap) implements NexusVarianceModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusVariance item, double value) {
        return Math.min(value, cap);
    }
}
