package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyPlanVersionRollupAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyPlanVersionRollupModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyPlanVersionRollup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
