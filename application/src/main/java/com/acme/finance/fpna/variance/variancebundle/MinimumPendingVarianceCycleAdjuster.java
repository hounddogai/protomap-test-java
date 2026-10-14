package com.acme.finance.fpna.variance.variancebundle;

public record MinimumPendingVarianceCycleAdjuster(double minimum) implements PendingVarianceCycleStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingVarianceCycle item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
