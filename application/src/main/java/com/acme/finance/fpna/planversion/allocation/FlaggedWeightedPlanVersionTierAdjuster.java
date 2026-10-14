package com.acme.finance.fpna.planversion.allocation;

import com.acme.finance.kit.flags.Registry;

public record FlaggedWeightedPlanVersionTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements WeightedPlanVersionTierModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(WeightedPlanVersionTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
