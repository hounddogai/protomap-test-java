package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackHeadcountPlanBundleAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackHeadcountPlanBundleModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackHeadcountPlanBundle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
