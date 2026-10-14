package com.acme.finance.credit.covenant.covenantrecord;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyCovenantTargetAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyCovenantTargetStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyCovenantTarget item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
