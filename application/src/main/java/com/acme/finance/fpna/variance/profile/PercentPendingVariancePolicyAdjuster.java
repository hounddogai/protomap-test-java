package com.acme.finance.fpna.variance.profile;

public record PercentPendingVariancePolicyAdjuster(double percent) implements PendingVariancePolicyFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingVariancePolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
