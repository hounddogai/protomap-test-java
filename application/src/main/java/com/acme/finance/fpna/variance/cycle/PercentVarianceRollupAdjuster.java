package com.acme.finance.fpna.variance.cycle;

public record PercentVarianceRollupAdjuster(double percent) implements VarianceRollupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VarianceRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
