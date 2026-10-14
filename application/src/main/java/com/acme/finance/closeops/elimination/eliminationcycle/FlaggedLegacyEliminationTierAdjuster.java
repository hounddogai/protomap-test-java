package com.acme.finance.closeops.elimination.eliminationcycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLegacyEliminationTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements LegacyEliminationTierModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LegacyEliminationTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
