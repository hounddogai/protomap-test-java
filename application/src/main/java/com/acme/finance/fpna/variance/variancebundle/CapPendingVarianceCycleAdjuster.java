package com.acme.finance.fpna.variance.variancebundle;

public record CapPendingVarianceCycleAdjuster(double cap) implements PendingVarianceCycleStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingVarianceCycle item, double value) {
        return Math.min(value, cap);
    }
}
