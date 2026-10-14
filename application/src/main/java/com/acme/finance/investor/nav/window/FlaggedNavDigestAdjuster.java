package com.acme.finance.investor.nav.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNavDigestAdjuster(Registry flags, String flag, double percent) implements NavDigestStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NavDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
