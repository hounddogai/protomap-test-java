package com.acme.finance.fpna.variance.preference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalVarianceSlotAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalVarianceSlotModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalVarianceSlot item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
