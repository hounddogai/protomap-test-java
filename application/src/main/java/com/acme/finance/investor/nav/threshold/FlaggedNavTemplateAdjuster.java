package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNavTemplateAdjuster(Registry flags, String flag, double percent) implements NavTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NavTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
