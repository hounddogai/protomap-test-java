package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSpendLimitGroupAdjuster(
        Registry flags,
        String flag,
        double percent) implements SpendLimitGroupModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SpendLimitGroup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
