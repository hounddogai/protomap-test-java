package com.acme.finance.fpna.planversion.policy;

public record MinimumAdaptivePlanVersionRuleAdjuster(double minimum) implements AdaptivePlanVersionRuleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptivePlanVersionRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
