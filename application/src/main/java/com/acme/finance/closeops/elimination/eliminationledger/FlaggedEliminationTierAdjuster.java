package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedEliminationTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements EliminationTierAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(EliminationTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
