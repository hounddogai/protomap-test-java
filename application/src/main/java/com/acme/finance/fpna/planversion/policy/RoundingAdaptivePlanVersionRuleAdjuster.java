package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptivePlanVersionRuleAdjuster(double step) implements AdaptivePlanVersionRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptivePlanVersionRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
