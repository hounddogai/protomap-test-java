package com.acme.finance.fpna.variance.variancebundle;

public record PercentPendingVarianceCycleAdjuster(double percent) implements PendingVarianceCycleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingVarianceCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
