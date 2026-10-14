package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDeferralTierAdjuster(Registry flags, String flag, double percent) implements DeferralTierFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DeferralTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
