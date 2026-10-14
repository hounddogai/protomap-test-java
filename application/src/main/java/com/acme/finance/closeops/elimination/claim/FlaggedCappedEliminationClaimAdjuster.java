package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCappedEliminationClaimAdjuster(
        Registry flags,
        String flag,
        double percent) implements CappedEliminationClaimAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CappedEliminationClaim item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
