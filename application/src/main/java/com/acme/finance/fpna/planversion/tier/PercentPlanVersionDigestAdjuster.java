package com.acme.finance.fpna.planversion.tier;

public record PercentPlanVersionDigestAdjuster(double percent) implements PlanVersionDigestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
