package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredAccrualClaimAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredAccrualClaimModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredAccrualClaim item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
