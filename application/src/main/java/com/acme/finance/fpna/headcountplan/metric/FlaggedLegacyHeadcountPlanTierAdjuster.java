package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyHeadcountPlanTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyHeadcountPlanTierFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyHeadcountPlanTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
