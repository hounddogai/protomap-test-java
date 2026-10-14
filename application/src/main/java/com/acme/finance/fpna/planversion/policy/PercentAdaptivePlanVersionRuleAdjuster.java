package com.acme.finance.fpna.planversion.policy;

public record PercentAdaptivePlanVersionRuleAdjuster(double percent) implements AdaptivePlanVersionRuleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AdaptivePlanVersionRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
