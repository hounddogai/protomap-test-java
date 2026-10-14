package com.acme.finance.fpna.planversion.versionrollup;

public record PercentLegacyPlanVersionRollupAdjuster(double percent) implements LegacyPlanVersionRollupModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LegacyPlanVersionRollup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
