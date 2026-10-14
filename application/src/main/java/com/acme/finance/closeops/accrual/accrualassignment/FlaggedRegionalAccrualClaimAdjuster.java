package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalAccrualClaimAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalAccrualClaimStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalAccrualClaim item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
