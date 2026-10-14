package com.acme.finance.credit.covenant.rule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingCovenantBaselineAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingCovenantBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingCovenantBaseline item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
