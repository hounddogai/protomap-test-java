package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNavBaselineAdjuster(Registry flags, String flag, double percent) implements NavBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NavBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
