package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCovenantClaimAdjuster(Registry flags, String flag, double percent) implements CovenantClaimStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CovenantClaim item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
