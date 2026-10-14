package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedNavProfileAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedNavProfileModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedNavProfile item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
