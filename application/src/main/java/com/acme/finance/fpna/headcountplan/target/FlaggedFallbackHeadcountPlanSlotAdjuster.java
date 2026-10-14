package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackHeadcountPlanSlotAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackHeadcountPlanSlotFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackHeadcountPlanSlot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
