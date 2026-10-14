package com.acme.finance.fpna.variance.recorditem;

public record PercentVariancePolicyAdjuster(double percent) implements VariancePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(VariancePolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
