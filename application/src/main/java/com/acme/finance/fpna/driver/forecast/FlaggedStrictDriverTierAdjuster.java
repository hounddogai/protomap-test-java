package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictDriverTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictDriverTierFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictDriverTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
