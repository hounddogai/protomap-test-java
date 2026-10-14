package com.acme.finance.fpna.variance.bundle;

public record PercentVarianceCycleAdjuster(double percent) implements VarianceCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
