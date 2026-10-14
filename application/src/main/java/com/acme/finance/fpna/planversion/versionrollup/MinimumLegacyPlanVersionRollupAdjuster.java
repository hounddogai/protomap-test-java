package com.acme.finance.fpna.planversion.versionrollup;

public record MinimumLegacyPlanVersionRollupAdjuster(double minimum) implements LegacyPlanVersionRollupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LegacyPlanVersionRollup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
