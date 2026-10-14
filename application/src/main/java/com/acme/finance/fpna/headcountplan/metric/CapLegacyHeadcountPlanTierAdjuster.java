package com.acme.finance.fpna.headcountplan.metric;

public record CapLegacyHeadcountPlanTierAdjuster(double cap) implements LegacyHeadcountPlanTierFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyHeadcountPlanTier item, double value) {
        return Math.min(value, cap);
    }
}
