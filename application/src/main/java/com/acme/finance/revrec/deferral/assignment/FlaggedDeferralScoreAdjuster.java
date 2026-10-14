package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDeferralScoreAdjuster(Registry flags, String flag, double percent) implements DeferralScoreStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DeferralScore item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
