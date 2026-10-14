package com.acme.finance.fpna.variance.cycle;

public record PercentRegionalVarianceAllocationAdjuster(double percent) implements RegionalVarianceAllocationModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalVarianceAllocation item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
