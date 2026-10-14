package com.acme.finance.fpna.planversion.tier;

public record CapTieredPlanVersionRuleAdjuster(double cap) implements TieredPlanVersionRuleAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TieredPlanVersionRule item, double value) {
        return Math.min(value, cap);
    }
}
