package com.acme.finance.taxops.nexus.checkpoint;

public record MinimumNexusVarianceAdjuster(double minimum) implements NexusVarianceModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusVariance item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
