package com.acme.finance.fpna.planversion.versionrollup;

public record CapLegacyPlanVersionRollupAdjuster(double cap) implements LegacyPlanVersionRollupModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyPlanVersionRollup item, double value) {
        return Math.min(value, cap);
    }
}
