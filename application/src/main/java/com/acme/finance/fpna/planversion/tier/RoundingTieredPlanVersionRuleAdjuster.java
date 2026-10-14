package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredPlanVersionRuleAdjuster(double step) implements TieredPlanVersionRuleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredPlanVersionRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
